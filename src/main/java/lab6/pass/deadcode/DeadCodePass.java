package lab6.pass.deadcode;

import lab6.pass.CFG;
import lab6.pass.Pass;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMBuilderRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public class DeadCodePass implements Pass {
  private final Set<LLVMBasicBlockRef> visitedBB = new HashSet<>();
  private final Map<LLVMValueRef, LLVMBasicBlockRef> brTarget = new HashMap<>();
  private CFG cfg;

  @Override
  public void accept(CFG cfg) {
    this.cfg = cfg;
    init();
    reduceUnreachableBasicBlock();
    mergeBr();
  }

  private void init() {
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
      bbToDelete.forEach(LLVM::LLVMRemoveBasicBlockFromParent);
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

    for (LLVMBasicBlockRef bb : singleBrBB) {
      LLVMValueRef br = LLVM.LLVMGetFirstInstruction(bb);
      LLVMBasicBlockRef nextBB = LLVM.LLVMValueAsBasicBlock(LLVM.LLVMGetOperand(br, 0));
      Set<LLVMBasicBlockRef> pres = Set.copyOf(cfg.getAllPredecessors(bb));
      for (LLVMBasicBlockRef prevBB : pres) {
        LLVMValueRef oldBr = LLVM.LLVMGetBasicBlockTerminator(prevBB);
        LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
        LLVM.LLVMPositionBuilderAtEnd(builder, prevBB);
        if (LLVM.LLVMGetNumOperands(oldBr) == 1) {
          LLVM.LLVMInsertIntoBuilder(builder, br);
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
        cfg.remove(prevBB, bb);
        cfg.link(prevBB, nextBB);
      }
    }
  }

  private void updateBr(LLVMValueRef br, LLVMBasicBlockRef bb) {
    LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
    LLVM.LLVMPositionBuilderBefore(builder, br);
    LLVM.LLVMBuildBr(builder, bb);
    LLVM.LLVMDisposeBuilder(builder);
    LLVM.LLVMInstructionEraseFromParent(br);
  }

}
