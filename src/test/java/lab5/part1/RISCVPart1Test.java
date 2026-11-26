package lab5.part1;

import lab5.RISCVBaseTest;

import java.io.IOException;
import java.nio.file.Path;

public class RISCVPart1Test extends RISCVBaseTest {
  @Override
  protected void check(Path output, Path refer) throws IOException, InterruptedException {
    checkRetVal(output, refer);
  }
}
