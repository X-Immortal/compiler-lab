package lab6.pass;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMModuleRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.Collection;

public class CFG {
  private final LLVMModuleRef mod;
  private final Multimap<LLVMBasicBlockRef, LLVMBasicBlockRef> successors = HashMultimap.create();
  private final Multimap<LLVMBasicBlockRef, LLVMBasicBlockRef> predecessors = HashMultimap.create();

  public CFG(LLVMModuleRef mod) {
    this.mod = mod;
    buildCFG();
  }

  private void buildCFG() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(mod);
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      LLVMValueRef inst = LLVM.LLVMGetBasicBlockTerminator(bb);
      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMBr) {
        if (LLVM.LLVMGetNumOperands(inst) == 1) {
          LLVMValueRef label = LLVM.LLVMGetOperand(inst, 0);
          LLVMBasicBlockRef nextBb = LLVM.LLVMValueAsBasicBlock(label);
          link(bb, nextBb);
        } else {
          LLVMBasicBlockRef trueBb = LLVM.LLVMGetSuccessor(inst, 0);
          LLVMBasicBlockRef falseBb = LLVM.LLVMGetSuccessor(inst, 1);
          link(bb, trueBb);
          link(bb, falseBb);
        }
      }
    }
  }

  public void link(LLVMBasicBlockRef begin, LLVMBasicBlockRef end) {
    successors.put(begin, end);
    predecessors.put(end, begin);
  }

  public void remove(LLVMBasicBlockRef begin, LLVMBasicBlockRef end) {
    successors.remove(begin, end);
    predecessors.remove(end, begin);
  }

  public Collection<LLVMBasicBlockRef> getAllSuccessors(LLVMBasicBlockRef bb) {
    return successors.get(bb);
  }

  public Collection<LLVMBasicBlockRef> getAllPredecessors(LLVMBasicBlockRef bb) {
    return predecessors.get(bb);
  }

  public LLVMModuleRef getMod() {
    return mod;
  }
}
