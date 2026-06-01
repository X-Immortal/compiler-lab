package lab6.pass.constprop;

import lab6.pass.CFG;
import lab6.pass.Pass;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public class ConstantPropagationPass implements Pass {
  private final Map<LLVMValueRef, Map<LLVMValueRef, DataFlowVal>> in = new HashMap<>();
  private final Map<LLVMValueRef, Map<LLVMValueRef, DataFlowVal>> out = new HashMap<>();
  private final Map<LLVMValueRef, DataFlowVal> globalVars = new HashMap<>();
  private final Queue<LLVMValueRef> worklist = new ArrayDeque<>();
  private CFG cfg;

  @Override
  public boolean accept(CFG cfg) {
    this.cfg = cfg;
    clear();
    init();
    analyzeDataFlow();
    return reduceConst();
  }

  private void clear() {
    in.clear();
    out.clear();
    globalVars.clear();
    worklist.clear();
  }

  private boolean reduceConst() {
    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    List<LLVMValueRef> instToDelete = new ArrayList<>();
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
           inst != null;
           inst = LLVM.LLVMGetNextInstruction(inst)) {
        if (LLVM.LLVMGetTypeKind(LLVM.LLVMTypeOf(inst)) != LLVM.LLVMVoidTypeKind) {
          DataFlowVal val = out.get(inst).get(inst);
          if (val.getType() == DataFlowVal.CONST) {
            LLVM.LLVMReplaceAllUsesWith(inst,
                LLVM.LLVMConstInt(LLVM.LLVMTypeOf(inst), val.getConstVal(), 1));
            instToDelete.add(inst);
          }
        }
      }
    }

    instToDelete.forEach(LLVM::LLVMInstructionEraseFromParent);
    return !instToDelete.isEmpty();
  }

  private void init() {
    for (LLVMValueRef gVar = LLVM.LLVMGetFirstGlobal(cfg.getMod());
         gVar != null;
         gVar = LLVM.LLVMGetNextGlobal(gVar)) {
      LLVMValueRef initVal = LLVM.LLVMGetInitializer(gVar);
      globalVars.put(gVar, DataFlowVal.getConst(initVal));
    }

    LLVMValueRef main = LLVM.LLVMGetFirstFunction(cfg.getMod());
    HashMap<LLVMValueRef, DataFlowVal> vars = new HashMap<>();
    LLVMValueRef first = null;
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(main);
          bb != null;
          bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
            inst != null;
            inst = LLVM.LLVMGetNextInstruction(inst)) {
        first = first == null ? inst : first;
        in.put(inst, new HashMap<>());
        out.put(inst, new HashMap<>());
        worklist.offer(inst);
        if (LLVM.LLVMGetTypeKind(LLVM.LLVMTypeOf(inst)) != LLVM.LLVMVoidTypeKind) {
          vars.put(inst, DataFlowVal.getUndef());
        }
//        else if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMStore) {
//          LLVMValueRef var = LLVM.LLVMGetOperand(inst, 1);
//          if (LLVM.LLVMIsAGlobalVariable(var) != null) {
//            globalVars.put(var, DataFlowVal.getNAC());
//          }
//        }
      }
    }

    in.get(first).putAll(globalVars);
    in.forEach((var, vals) -> {
      vals.putAll(vars);
    });

    out.forEach((var, vals) -> {
      vals.putAll(vars);
    });
  }

  private void analyzeDataFlow() {
    boolean first = true;
    while (!worklist.isEmpty()) {
      LLVMValueRef inst = worklist.poll();
      Map<LLVMValueRef, DataFlowVal> oldOut = out.get(inst);

      Map<LLVMValueRef, List<DataFlowVal>> outs = new HashMap<>();
      for (LLVMValueRef prev : getPredecessors(inst)) {
        out.get(prev).forEach((var, val) -> {
          outs.putIfAbsent(var, new ArrayList<>());
          outs.get(var).add(val);
        });
      }
      if (first) {
        first = false;
      } else {
        in.put(inst, meetAll(outs));
      }
      out.put(inst, transfer(inst));

      if (!out.get(inst).equals(oldOut)) {
        worklist.addAll(getAllSuccessors(inst));
      }
    }
  }

  private Collection<LLVMValueRef> getPredecessors(LLVMValueRef inst) {
    LLVMValueRef prev = LLVM.LLVMGetPreviousInstruction(inst);
    if (prev == null) {
      Set<LLVMBasicBlockRef> preBBs = cfg.getAllPredecessors(LLVM.LLVMGetInstructionParent(inst));
      ArrayList<LLVMValueRef> res = new ArrayList<>();
      for (LLVMBasicBlockRef preBB : preBBs) {
        res.add(LLVM.LLVMGetBasicBlockTerminator(preBB));
      }
      return res;
    } else {
      return List.of(prev);
    }
  }

  private Map<LLVMValueRef, DataFlowVal> meetAll(Map<LLVMValueRef, List<DataFlowVal>> outs) {
    Map<LLVMValueRef, DataFlowVal> res = new HashMap<>();
    outs.forEach(
        (var, vals) -> res.put(var, meet(vals)));
    return res;
  }

  private DataFlowVal meet(List<DataFlowVal> vals) {
    DataFlowVal only = DataFlowVal.getUndef();
    for (DataFlowVal val : vals) {
      if (val.getType() == DataFlowVal.NAC) {
        return val;
      } else if (val.getType() == DataFlowVal.CONST) {
        if (only.getType() == DataFlowVal.UNDEF) {
          only = val;
        } else if (!only.equals(val)) {
          return DataFlowVal.getNAC();
        }
      }
    }
    return only;
  }

  private Map<LLVMValueRef, DataFlowVal> transfer(LLVMValueRef inst) {
    Map<LLVMValueRef, DataFlowVal> inVals = in.get(inst);
    Map<LLVMValueRef, DataFlowVal> vals = new HashMap<>(inVals);

    int opcode = LLVM.LLVMGetInstructionOpcode(inst);
    switch (opcode) {
      case LLVM.LLVMAlloca:
        vals.put(inst, DataFlowVal.getUndef());
        break;
      case LLVM.LLVMStore:
        LLVMValueRef storeVal = LLVM.LLVMGetOperand(inst, 0);
        LLVMValueRef storeVar = LLVM.LLVMGetOperand(inst, 1);
//        if (LLVM.LLVMIsAGlobalVariable(storeVar) == null) {
          vals.put(storeVar, getVal(storeVal, vals));
//        }
        break;
      case LLVM.LLVMLoad:
      case LLVM.LLVMSExt:
        LLVMValueRef var = LLVM.LLVMGetOperand(inst, 0);
        vals.put(inst, getVal(var, vals));
        break;
      case LLVM.LLVMAdd:
      case LLVM.LLVMSub:
      case LLVM.LLVMMul:
      case LLVM.LLVMSDiv:
      case LLVM.LLVMSRem:
      case LLVM.LLVMICmp:
        vals.put(inst, evalBinary(inst, vals));
        break;
      default:
        break;
    }

    return vals;
  }

  private Collection<LLVMValueRef> getAllSuccessors(LLVMValueRef inst) {
    LLVMValueRef next = LLVM.LLVMGetNextInstruction(inst);
    if (next == null) {
      Set<LLVMBasicBlockRef> nextBBs = cfg.getAllSuccessors(LLVM.LLVMGetInstructionParent(inst));
      ArrayList<LLVMValueRef> res = new ArrayList<>();
      for (LLVMBasicBlockRef preBB : nextBBs) {
        res.add(LLVM.LLVMGetFirstInstruction(preBB));
      }
      return res;
    } else {
      return List.of(next);
    }
  }

  private DataFlowVal getVal(LLVMValueRef val, Map<LLVMValueRef, DataFlowVal> vals) {
    if (LLVM.LLVMIsAConstantInt(val) != null) {
      return DataFlowVal.getConst(val);
    }
//    else if (LLVM.LLVMIsAGlobalVariable(val) != null) {
//      return globalVars.get(val);
//    }
    else {
      return vals.getOrDefault(val, DataFlowVal.getUndef());
    }
  }

  private DataFlowVal evalBinary(LLVMValueRef inst, Map<LLVMValueRef, DataFlowVal> vals) {
    DataFlowVal lhs = getVal(LLVM.LLVMGetOperand(inst, 0), vals);
    DataFlowVal rhs = getVal(LLVM.LLVMGetOperand(inst, 1), vals);

    if (lhs.getType() == DataFlowVal.NAC || rhs.getType() == DataFlowVal.NAC) {
      return DataFlowVal.getNAC();
    }
    if (lhs.getType() == DataFlowVal.UNDEF || rhs.getType() == DataFlowVal.UNDEF) {
      return DataFlowVal.getUndef();
    }

    int opcode = LLVM.LLVMGetInstructionOpcode(inst);
    int lhsVal = (int) lhs.getConstVal();
    int rhsVal = (int) rhs.getConstVal();
    switch (opcode) {
      case LLVM.LLVMAdd:
        return DataFlowVal.getConst(lhsVal + rhsVal);
      case LLVM.LLVMSub:
        return DataFlowVal.getConst(lhsVal - rhsVal);
      case LLVM.LLVMMul:
        return DataFlowVal.getConst(lhsVal * rhsVal);
      case LLVM.LLVMSDiv:
        return DataFlowVal.getConst(lhsVal / rhsVal);
      case LLVM.LLVMSRem:
        return DataFlowVal.getConst(lhsVal % rhsVal);
      case LLVM.LLVMICmp:
        int pred = LLVM.LLVMGetICmpPredicate(inst);
        return DataFlowVal.getConst(evalIcmpConst(pred, lhsVal, rhsVal) ? 1 : 0);
      default:
        throw new RuntimeException("invalid operator");
    }
  }

  private boolean evalIcmpConst(int pred, long lhs, long rhs) {
    switch (pred) {
      case LLVM.LLVMIntEQ:
        return lhs == rhs;
      case LLVM.LLVMIntNE:
        return lhs != rhs;
      case LLVM.LLVMIntSLT:
        return lhs < rhs;
      case LLVM.LLVMIntSLE:
        return lhs <= rhs;
      case LLVM.LLVMIntSGT:
        return lhs > rhs;
      case LLVM.LLVMIntSGE:
        return lhs >= rhs;
      default:
        throw new RuntimeException("invalid compare predication");
    }
  }
}
