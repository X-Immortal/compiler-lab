package lab5.riscv.memory.allocator;

import lab5.riscv.memory.Space;
import lab5.riscv.memory.StackSlot;
import org.bytedeco.llvm.LLVM.LLVMValueRef;

public class NoneAllocator extends RegAllocator {
  @Override
  public Space allocate(LLVMValueRef var) {
    if (defined(var)) {
      return symTable.get(var);
    } else {
      StackSlot slot = getStackSlot(var);
      symTable.put(var, slot);
      return slot;
    }
  }

  @Override
  public void record(LLVMValueRef inst) {
  }

  @Override
  public void clear() {
  }
}
