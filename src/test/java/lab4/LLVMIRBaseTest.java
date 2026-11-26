package lab4;

import llvm.LLVMBaseTest;

import java.io.IOException;
import java.nio.file.Path;

public abstract class LLVMIRBaseTest extends LLVMBaseTest {
  @Override
  protected void check(Path output, Path refer) throws IOException, InterruptedException {
    checkResult(output, refer);
  }

  @Override
  protected void run(String[] args) throws IOException {
    LLVMIRHelper.handle(args);
  }
}
