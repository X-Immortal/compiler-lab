package lab5.riscv.memory.allocator;

import lab5.riscv.memory.GlobalVar;
import lab5.riscv.memory.Space;
import lab5.riscv.memory.StackSlot;
import lab5.riscv.memory.TempReg;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.*;

public abstract class RegAllocator {
  private static final Queue<TempReg> defaultTempRegs = TempReg.getInstances();

  protected final Map<LLVMValueRef, StackSlot> stackMap = new HashMap<>();
  protected final Map<LLVMValueRef, GlobalVar> globalVarMap = new HashMap<>();
  protected final Map<LLVMValueRef, Space> symTable = new HashMap<>();
  protected Queue<TempReg> tempRegs = new LinkedList<>(defaultTempRegs);

  private int stackSize = -1;

  protected boolean inStack(LLVMValueRef var) {
    return stackMap.containsKey(var);
  }

  protected StackSlot allocateStackSlot(LLVMValueRef var) {
    StackSlot slot = StackSlot.newSlot();
    stackMap.put(var, slot);
    return slot;
  }

  protected StackSlot getStackSlot(LLVMValueRef var) {
    if (inStack(var)) {
      return stackMap.get(var);
    } else {
      return allocateStackSlot(var);
    }
  }

  protected boolean defined(LLVMValueRef var) {
    return symTable.containsKey(var);
  }

  public void defineGlobalVar(LLVMValueRef gVar) {
    String name = LLVM.LLVMGetValueName(gVar).getString();
    GlobalVar var = new GlobalVar(name);
    globalVarMap.put(gVar, var);
    symTable.put(gVar, var);
  }

  public abstract Space allocate(LLVMValueRef var);

  public abstract void record(LLVMValueRef inst);

  private static int align16(int num) {
    return (num + 0xF) & ~0xF;
  }

  public int getStackSize() {
    int size = stackMap.size() * 4;
    if (stackSize < size) {
      stackSize = align16(size);
    }
    return stackSize;
  }

  public TempReg allocateTempReg() {
    if (tempRegs.isEmpty()) {
      throw new RuntimeException("no free temp reg!");
    }
    return tempRegs.poll();
  }

  public void releaseTempReg(TempReg reg) {
    tempRegs.offer(reg);
  }

  public void resetTempReg() {
    tempRegs = new LinkedList<>(defaultTempRegs);
  }

  public void reset() {
    resetTempReg();
    symTable.clear();
    symTable.putAll(globalVarMap);
  }

  public abstract void clear();
}
