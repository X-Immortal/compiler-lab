package lab5.riscv.memory.allocator;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.Space;
import lab5.riscv.memory.StackSlot;
import lab5.riscv.memory.VarReg;
import org.antlr.v4.runtime.misc.Pair;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public class LinearScanAllocator extends RegAllocator {
//  private final Set<LLVMValueRef> localVars = new HashSet<>();
  private final Map<LLVMValueRef, Pair<Integer, Integer>> liveIntervals = new HashMap<>();
  private final List<LLVMValueRef> activeVars = new LinkedList<>();
  private Queue<VarReg> freeVarRegs = VarReg.getInstances();

  private final RISCVBuilder builder;

  public LinearScanAllocator(RISCVBuilder builder) {
    this.builder = builder;
  }

  private static int lineCounter = 0;

  @Override
  public Space allocate(LLVMValueRef var) {
    if (defined(var)) {
      return symTable.get(var);
//    } else if (isLocalVar(var)) {
//      StackSlot slot = getStackSlot(var);
//      symTable.put(var, slot);
//      return slot;
    } else {
      expireOldIntervals(var);
      if (freeVarRegs.isEmpty()) {
        return spillAtInterval(var);
      } else {
        VarReg varReg = allocateVarReg();
        symTable.put(var, varReg);
        activeVars.add(var);
        return varReg;
      }
    }
  }

//  private boolean isLocalVar(LLVMValueRef var) {
//    return localVars.contains(var);
//  }

  private VarReg allocateVarReg() {
    return freeVarRegs.poll();
  }

  private int getStartpoint(LLVMValueRef var) {
    return liveIntervals.get(var).a;
  }

  private int getEndpoint(LLVMValueRef var) {
    return liveIntervals.get(var).b;
  }

  private void expireOldIntervals(LLVMValueRef var) {
    activeVars.sort((v1, v2) ->
        getEndpoint(v1) - getEndpoint(v2));
    Iterator<LLVMValueRef> itr = activeVars.iterator();
    while (itr.hasNext()) {
      LLVMValueRef v = itr.next();
      if (getEndpoint(v) >= getStartpoint(var)) {
        return;
      }
      itr.remove();
      releaseVarReg(v);
    }
  }

  private void releaseVarReg(LLVMValueRef var) {
    StackSlot slot = getStackSlot(var);
    VarReg reg = (VarReg) symTable.get(var);
    symTable.put(var, slot);
    freeVarRegs.offer(reg);
    symTable.remove(var);
  }

  private Space spillAtInterval(LLVMValueRef var) {
    activeVars.sort((v1, v2) ->
        getEndpoint(v1) - getEndpoint(v2));
    LLVMValueRef lastV = activeVars.get(activeVars.size() - 1);
    if (getEndpoint(lastV) > getEndpoint(var)) {
      VarReg reg = spill(lastV);
      symTable.put(var, reg);
      activeVars.remove(lastV);
      activeVars.add(var);
      return reg;
    } else {
      StackSlot slot = getStackSlot(var);
      symTable.put(var, slot);
      return slot;
    }
  }

  private static int nextLineNo() {
    return ++lineCounter;
  }

  private static int curLineNo() {
    return lineCounter;
  }

  @Override
  public void record(LLVMValueRef inst) {
    int lineNo = nextLineNo();
    int opNum = LLVM.LLVMGetNumOperands(inst);
    for (int i = 0; i < opNum; i++) {
      LLVMValueRef op = LLVM.LLVMGetOperand(inst, i);
      if (liveIntervals.containsKey(op)) {
        int startpoint = liveIntervals.get(op).a;
        liveIntervals.put(op, new Pair<>(startpoint, lineNo));
      }
    }

    if (LLVM.LLVMGetTypeKind(LLVM.LLVMTypeOf(inst)) != LLVM.LLVMVoidTypeKind) {
//      if (LLVM.LLVMGetInstructionOpcode(inst) == LLVM.LLVMAlloca) {
//        localVars.add(inst);
//      } else {
        liveIntervals.put(inst, new Pair<>(lineNo, lineNo));
//      }
    }

    fixAlloca();
  }

  private void fixAlloca() {
    Map<LLVMValueRef, Pair<Integer, Integer>> buf = new HashMap<>();
    liveIntervals.forEach(
        (v, pair) -> {
          if (LLVM.LLVMIsAInstruction(v) != null &&
            LLVM.LLVMGetInstructionOpcode(v) == LLVM.LLVMAlloca) {
            buf.put(v, new Pair<>(pair.a, curLineNo()));
          }
        }
    );
    liveIntervals.putAll(buf);
  }

  @Override
  public void reset() {
    super.reset();
    activeVars.clear();
    freeVarRegs = VarReg.getInstances();
  }

  @Override
  public void clear() {
    for (LLVMValueRef v : activeVars) {
      spill(v);
    }
    activeVars.clear();
    freeVarRegs = VarReg.getInstances();
//    liveIntervals.clear();
  }

  private VarReg spill(LLVMValueRef var) {
    StackSlot slot = getStackSlot(var);
    VarReg reg = (VarReg) symTable.get(var);
    slot.set(builder, this, reg);
    symTable.put(var, slot);
    return reg;
  }
}
