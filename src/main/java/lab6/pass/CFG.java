package lab6.pass;

import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMModuleRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public class CFG {
  private final LLVMModuleRef mod;
  private final Map<LLVMBasicBlockRef, Set<LLVMBasicBlockRef>> successors = new HashMap<>();
  private final Map<LLVMBasicBlockRef, Set<LLVMBasicBlockRef>> predecessors = new HashMap<>();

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
    successors.putIfAbsent(begin, new HashSet<>());
    successors.get(begin).add(end);
    predecessors.putIfAbsent(end, new HashSet<>());
    predecessors.get(end).add(begin);
  }

  public void remove(LLVMBasicBlockRef begin, LLVMBasicBlockRef end) {
    successors.get(begin).remove(end);
    predecessors.get(end).remove(begin);
  }

  public Set<LLVMBasicBlockRef> getAllSuccessors(LLVMBasicBlockRef bb) {
    return successors.getOrDefault(bb, Set.of());
  }

  public Set<LLVMBasicBlockRef> getAllPredecessors(LLVMBasicBlockRef bb) {
    return predecessors.getOrDefault(bb, Set.of());
  }

  public void removeBasicBlock(LLVMBasicBlockRef bb) {
    Set<LLVMBasicBlockRef> sucs = successors.get(bb);
    if (sucs != null) {
      for (LLVMBasicBlockRef suc : sucs) {
        predecessors.get(suc).remove(bb);
      }
    }

    Set<LLVMBasicBlockRef> pres = predecessors.get(bb);
    if (pres != null) {
      for (LLVMBasicBlockRef pre : pres) {
        successors.get(pre).remove(bb);
      }
    }

    successors.remove(bb);
    predecessors.remove(bb);
  }

  public LLVMModuleRef getMod() {
    return mod;
  }
}
