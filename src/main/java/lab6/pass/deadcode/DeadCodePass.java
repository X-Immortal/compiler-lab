package lab6.pass.deadcode;

import lab6.pass.CFG;
import lab6.pass.Pass;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMBuilderRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public class DeadCodePass implements Pass {
  private CFG cfg;
  private boolean changed = false;

  @Override
  public boolean accept(CFG cfg) {
    this.cfg = cfg;
    clear();
    fixCondBr();
    trySimplifyBr();
//    reduceUnreachableBasicBlock();
//    mergeBr();
//    fixCondBr();
//    mergeBasicBlock();
    return changed;
  }

  private void clear() {
    changed = false;
  }

  private void fixCondBr() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      LLVMValueRef inst = LLVM.LLVMGetBasicBlockTerminator(bb);
      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMBr &&
          LLVM.LLVMGetNumOperands(inst) != 1) {
        LLVMBasicBlockRef trueBB = LLVM.LLVMGetSuccessor(inst, 0);
        LLVMBasicBlockRef falseBB = LLVM.LLVMGetSuccessor(inst, 1);
        if (trueBB.equals(falseBB)) {
          updateBr(inst, trueBB);
          changed = true;
        }
      }
    }
  }

  private void trySimplifyBr() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      LLVMValueRef inst = LLVM.LLVMGetBasicBlockTerminator(bb);
      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMBr &&
          LLVM.LLVMGetNumOperands(inst) != 1) {
        LLVMValueRef condPtr = LLVM.LLVMGetOperand(inst, 0);
        if (LLVM.LLVMIsAConstantInt(condPtr) != null) {
          long cond = LLVM.LLVMConstIntGetSExtValue(condPtr);
          LLVMBasicBlockRef trueBB = LLVM.LLVMGetSuccessor(inst, 0);
          LLVMBasicBlockRef falseBB = LLVM.LLVMGetSuccessor(inst, 1);
          LLVMBasicBlockRef brBB = LLVM.LLVMGetInstructionParent(inst);
          if (cond != 0) {
            updateBr(inst, trueBB);
            cfg.remove(brBB, falseBB);
          } else {
            updateBr(inst, falseBB);
            cfg.remove(brBB, trueBB);
          }
          changed = true;
        }
      }
    }
  }

  private void reduceUnreachableBasicBlock() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    while (true) {
      List<LLVMBasicBlockRef> bbToDelete = new ArrayList<>();
      LLVMBasicBlockRef entryBB = LLVM.LLVMGetFirstBasicBlock(main);
      for (LLVMBasicBlockRef bb = LLVM.LLVMGetNextBasicBlock(entryBB);
           bb != null;
           bb = LLVM.LLVMGetNextBasicBlock(bb)) {
        if (cfg.getAllPredecessors(bb).isEmpty()) {
          cfg.removeBasicBlock(bb);
          bbToDelete.add(bb);
        }
      }
      if (bbToDelete.isEmpty()) break;
      bbToDelete.forEach(LLVM::LLVMDeleteBasicBlock);
      changed = true;
    }
  }

  private void mergeBr() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    Set<LLVMBasicBlockRef> singleBrBB = new HashSet<>();
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMBr &&
          LLVM.LLVMGetNumOperands(inst) == 1) {
        singleBrBB.add(bb);
      }
    }

    boolean changed = false;
    for (LLVMBasicBlockRef bb : singleBrBB) {
      LLVMValueRef br = LLVM.LLVMGetFirstInstruction(bb);
      LLVMBasicBlockRef nextBB = LLVM.LLVMGetSuccessor(br, 0);
      if (bb.equals(nextBB)) {
        if (cfg.getAllPredecessors(bb).size() == 1) {
          cfg.removeBasicBlock(bb);
          LLVM.LLVMDeleteBasicBlock(bb);
        } else {
          continue;
        }
      }
      for (LLVMBasicBlockRef prevBB : cfg.getAllPredecessors(bb)) {
        LLVMValueRef oldBr = LLVM.LLVMGetBasicBlockTerminator(prevBB);
        LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
        LLVM.LLVMPositionBuilderAtEnd(builder, prevBB);
        if (LLVM.LLVMGetNumOperands(oldBr) == 1) {
          LLVM.LLVMBuildBr(builder, nextBB);
        } else {
          LLVMValueRef cond = LLVM.LLVMGetOperand(oldBr, 0);
          LLVMBasicBlockRef trueBB = LLVM.LLVMGetSuccessor(oldBr, 0);
          LLVMBasicBlockRef falseBB = LLVM.LLVMGetSuccessor(oldBr, 1);
          if (trueBB.equals(bb)) {
            LLVM.LLVMBuildCondBr(builder, cond, nextBB, falseBB);
          } else {
            LLVM.LLVMBuildCondBr(builder, cond, trueBB, nextBB);
          }
        }
        LLVM.LLVMInstructionEraseFromParent(oldBr);
        LLVM.LLVMDisposeBuilder(builder);
        cfg.link(prevBB, nextBB);
      }
      LLVMBasicBlockRef entryBB = LLVM.LLVMGetFirstBasicBlock(main);
      if (!bb.equals(entryBB) || cfg.getAllPredecessors(nextBB).size() == 1) {
        cfg.removeBasicBlock(bb);
        LLVM.LLVMDeleteBasicBlock(bb);
        changed = true;
      }
    }

    if (changed)  this.changed = true;
  }

  private void mergeBasicBlock() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    Set<LLVMValueRef> brToDelete = new HashSet<>();
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      LLVMValueRef inst = LLVM.LLVMGetBasicBlockTerminator(bb);
      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMBr) {
        if (LLVM.LLVMGetNumOperands(inst) == 1) {
          LLVMBasicBlockRef nextBB = LLVM.LLVMGetSuccessor(inst, 0);
          if (cfg.getAllPredecessors(nextBB).size() == 1) {
            brToDelete.add(inst);
          }
        }
      }
    }

    for (LLVMValueRef br : brToDelete) {
      LLVMBasicBlockRef nextBB = LLVM.LLVMGetSuccessor(br, 0);
      LLVMBasicBlockRef bb = LLVM.LLVMGetInstructionParent(br);
      LLVM.LLVMInstructionEraseFromParent(br);
      moveInstructions(bb, nextBB);
      for (LLVMBasicBlockRef suc : cfg.getAllSuccessors(nextBB)) {
        cfg.link(bb, suc);
      }
      cfg.removeBasicBlock(nextBB);
      LLVM.LLVMDeleteBasicBlock(nextBB);
    }

    if (!brToDelete.isEmpty())  changed = true;
  }

  private void moveInstructions(LLVMBasicBlockRef dest, LLVMBasicBlockRef src) {
    LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
    LLVM.LLVMPositionBuilderAtEnd(builder, dest);
    List<LLVMValueRef> instToMove = new ArrayList<>();
    for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(src);
         inst != null;
         inst = LLVM.LLVMGetNextInstruction(inst)) {
      instToMove.add(inst);
    }
    for (LLVMValueRef inst : instToMove) {
      LLVM.LLVMInstructionRemoveFromParent(inst);
      LLVM.LLVMInsertIntoBuilder(builder, inst);
    }
    LLVM.LLVMDisposeBuilder(builder);
  }

  private void updateBr(LLVMValueRef br, LLVMBasicBlockRef bb) {
    LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
    LLVM.LLVMPositionBuilderBefore(builder, br);
    LLVM.LLVMBuildBr(builder, bb);
    LLVM.LLVMDisposeBuilder(builder);
    LLVM.LLVMInstructionEraseFromParent(br);
  }
}
