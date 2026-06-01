package lab6.pass.unusedvar;

import lab6.pass.CFG;
import lab6.pass.Pass;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UnusedVariablePass implements Pass {
  private final Map<LLVMValueRef, List<LLVMValueRef>> unusedVarDef = new HashMap<>();
  private CFG cfg;

  @Override
  public boolean accept(CFG cfg) {
    this.cfg = cfg;
    clear();
    init();
    analyze();
    return reduceUnusedVar();
  }

  private void clear() {
    unusedVarDef.clear();
  }

  private boolean reduceUnusedVar() {
    unusedVarDef.values().forEach(
        list -> list.forEach(LLVM::LLVMInstructionEraseFromParent)
    );
    return !unusedVarDef.isEmpty();
  }

  private void init() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
           inst != null;
           inst = LLVM.LLVMGetNextInstruction(inst)) {
        int opcode = LLVM.LLVMGetInstructionOpcode(inst);
        switch (opcode) {
          case LLVM.LLVMAlloca:
            addUnusedVarDef(inst, inst);
            break;
          case LLVM.LLVMStore:
            LLVMValueRef storeVar = LLVM.LLVMGetOperand(inst, 1);
//            if (LLVM.LLVMIsAGlobalVariable(storeVar) == null) {
              addUnusedVarDef(storeVar, inst);
//            }
            break;
          default:
            break;
        }
      }
    }
  }

  private void analyze() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
           inst != null;
           inst = LLVM.LLVMGetNextInstruction(inst)) {
        if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMLoad) {
          removeUnusedVar(LLVM.LLVMGetOperand(inst, 0));
        }
      }
    }
  }

  private void addUnusedVarDef(LLVMValueRef localVar, LLVMValueRef inst) {
    unusedVarDef.putIfAbsent(localVar, new ArrayList<>());
    unusedVarDef.get(localVar).add(inst);
  }

  private void removeUnusedVar(LLVMValueRef localVar) {
    unusedVarDef.remove(localVar);
  }
}
