package lab5.riscv.memory;

import org.bytedeco.llvm.LLVM.LLVMValueRef;

public class NoneAllocator extends RegAllocator {
  @Override
  public Space allocate(LLVMValueRef var) {
    if (defined(var)) {
      return symTable.get(var);
    } else {
      return symTable.put(var, allocateStackSlot(var));
    }
  }
}
