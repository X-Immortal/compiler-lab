package lab5;

import lab5.riscv.memory.allocator.RegAllocator;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

public class AllocatorTrigger {
  private final RegAllocator allocator;

  public AllocatorTrigger(RegAllocator allocator) {
    this.allocator = allocator;
  }

  public void accept(LLVMValueRef inst) {
    int opcode = LLVM.LLVMGetInstructionOpcode(inst);
    switch (opcode) {
      case LLVM.LLVMAlloca:
      case LLVM.LLVMLoad:
      case LLVM.LLVMAdd:
      case LLVM.LLVMSub:
      case LLVM.LLVMMul:
      case LLVM.LLVMSDiv:
      case LLVM.LLVMSRem:
      case LLVM.LLVMICmp:
      case LLVM.LLVMSExt:
        allocator.allocate(inst);
        break;
      default:
        break;
    }
  }
}
