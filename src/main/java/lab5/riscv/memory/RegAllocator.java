package lab5.riscv.memory;

import org.bytedeco.llvm.LLVM.LLVMValueRef;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public abstract class RegAllocator {
  private static final Queue<TempReg> defaultTempRegs = new LinkedList<>();

  protected final Map<LLVMValueRef, StackSlot> stackMap = new HashMap<>();
  protected final Map<LLVMValueRef, Space> symTable = new HashMap<>();
  protected Queue<TempReg> tempRegs = new LinkedList<>(defaultTempRegs);

  private int stackSize = -1;

  static {
    defaultTempRegs.offer(TempReg.getInstance(RegInfo.T0));
    defaultTempRegs.offer(TempReg.getInstance(RegInfo.T1));
  }

  protected boolean inStack(LLVMValueRef var) {
    return stackMap.containsKey(var);
  }

  protected StackSlot allocateStackSlot(LLVMValueRef var) {
    StackSlot slot = StackSlot.newSlot();
    stackMap.put(var, slot);
    return slot;
  }

  protected boolean defined(LLVMValueRef var) {
    return symTable.containsKey(var);
  }

  public abstract Space allocate(LLVMValueRef var);

  private static int align16(int num) {
    return (num + 0xF) & ~0xF;
  }

  public int getStackSize() {
    if (stackSize < 0) {
      stackSize = align16(stackMap.size());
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
}
