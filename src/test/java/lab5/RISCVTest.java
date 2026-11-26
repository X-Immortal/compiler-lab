package lab5;

import java.io.IOException;
import java.nio.file.Path;

public class RISCVTest extends RISCVBaseTest {
  @Override
  protected void check(Path output, Path refer) throws IOException, InterruptedException {
    checkRetVal(output, refer);
    checkMemoryAccess(output, refer);
  }
}
