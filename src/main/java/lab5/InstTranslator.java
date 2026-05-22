package lab5;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.register.Register;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

public class InstTranslator {
  private final RISCVBuilder builder;

  public InstTranslator(RISCVBuilder builder) {
    this.builder = builder;
  }

  void handleRet(LLVMValueRef inst) {
    LLVMValueRef retVal = LLVM.LLVMGetOperand(inst, 0);
    if (LLVM.LLVMIsAConstantInt(retVal) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(retVal);
      builder.buildLi(Register.A0, imm);
    } else {
      throw new RuntimeException("not implemented");
    }
  }
}
