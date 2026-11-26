package lab6;

import llvm.LLVMBaseTest;

import java.io.IOException;
import java.nio.file.Path;

public abstract class OptBaseTest extends LLVMBaseTest {
  @Override
  protected void run(String[] args) throws IOException {
    OptHelper.handle(args);
  }

  @Override
  protected void check(Path output, Path refer) throws IOException, InterruptedException {
    checkResult(output, refer);
  }
}
