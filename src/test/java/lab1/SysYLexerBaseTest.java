package lab1;

import common.BaseTest;
import common.TestMethod;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;

public abstract class SysYLexerBaseTest extends BaseTest {
  protected static final PrintStream systemErr = System.err;
  protected ByteArrayOutputStream buf = null;

  @BeforeEach
  public void setErr() {
    buf = new ByteArrayOutputStream();
    System.setErr(new PrintStream(buf));
  }

  protected void runProg(Path input) throws IOException {
    String[] args = {input.toString()};
    SysYLexerHelper.lexicalAnalysis(args);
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
  public void restoreErr() {
    System.setErr(systemErr);
    buf = null;
  }
}
