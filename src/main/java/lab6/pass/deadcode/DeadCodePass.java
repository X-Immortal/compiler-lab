package lab6.pass.deadcode;

import lab6.pass.CFG;
import lab6.pass.Pass;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMBuilderRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.ArrayList;
import java.util.List;

public class DeadCodePass implements Pass {
  private CFG cfg;

  @Override
  public void accept(CFG cfg) {
    this.cfg = cfg;
    init();
    reduceBasicBlock();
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

  private void reduceBasicBlock() {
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

  private void updateBr(LLVMValueRef br, LLVMBasicBlockRef bb) {
    LLVMBuilderRef builder = LLVM.LLVMCreateBuilder();
    LLVM.LLVMPositionBuilderBefore(builder, br);
    LLVM.LLVMBuildBr(builder, bb);
    LLVM.LLVMDisposeBuilder(builder);
    LLVM.LLVMInstructionEraseFromParent(br);
  }
}
