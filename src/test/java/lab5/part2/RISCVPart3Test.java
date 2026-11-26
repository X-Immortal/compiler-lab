package lab5.part2;

import lab5.RISCVBaseTest;

import java.io.IOException;
import java.nio.file.Path;

public class RISCVPart3Test extends RISCVBaseTest {
  @Override
  protected void check(Path output, Path refer) throws IOException, InterruptedException {
    checkRetVal(output, refer);
    checkMemoryAccess(output, refer);
  }
}
