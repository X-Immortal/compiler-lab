package lab2;

import common.BaseTest;
import common.TestMethod;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;

public abstract class SysYParserBaseTest extends BaseTest {
  protected static final PrintStream systemOut = System.out;
  protected ByteArrayOutputStream buf = null;

  @BeforeEach
  public void setOut() {
    buf = new ByteArrayOutputStream();
    System.setOut(new PrintStream(buf));
  }

  protected void runProg(Path input) throws IOException {
    String[] args = {input.toString()};
    SysYParserHelper.handle(args);
  }

  protected abstract void check(Path refer) throws IOException;

  @TestMethod
  public void testCase(Path input) {
    String fileName = input.getFileName().toString().replace(".sy", ".out");
    Path refer = input.resolveSibling(fileName);
    try {
      runProg(input);
      check(refer);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  @AfterEach
  public void restoreOut() {
    System.setOut(systemOut);
    buf = null;
  }
}
