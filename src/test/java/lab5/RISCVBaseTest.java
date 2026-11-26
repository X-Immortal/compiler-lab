package lab5;

import common.BaseTest;
import common.TestMethod;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class RISCVBaseTest extends BaseTest {
  protected static final String A0_OUTPUT = "(?s).+" +
      "Program terminated by calling exit\\R" +
      "a0\\s+0x([\\da-fA-F]{8})";
  protected static final String IC_OUTPUT = "(?s).+" +
      "Program terminated by calling exit\\R" +
      "All instructions executed: (\\d+)\\R" +
      "Load instructions executed: (\\d+)\\R" +
      "Store instructions executed: (\\d+)";
  protected static final double MEM_ACC_LIMIT_RATE = 1.5;

  @BeforeEach
  public void buildOutputDir() throws IOException {
    Files.createDirectories(OUTPUT_DIR);
  }

  protected void checkRetVal(Path output, Path refer) throws IOException, InterruptedException {
    int expected = getRetVal(refer);
    int actual = getRetVal(output);
    Assertions.assertEquals(expected, actual, "Your return value is error!");
  }

  protected void checkMemoryAccess(Path output, Path refer) throws IOException, InterruptedException {
    MemAccInfo outputInfo = getMemAccInfo(output);
    MemAccInfo referInfo = getMemAccInfo(refer);
    int load = outputInfo.load;
    int store = outputInfo.store;
    int total = load + store;
    int refTotal = referInfo.load + referInfo.store;
    System.out.printf("Memory access info of your output: %n");
    System.out.printf("load: %d%n", load);
    System.out.printf("store: %d%n", store);
    System.out.printf("total: %d%n", total);

    if (refTotal == 0) {
      System.out.println("reference total: 0");
      Assertions.assertEquals(0, total, "Too many memory access instructions!");
    } else {
      double rate = total * 1.0 / refTotal;
      System.out.printf("%.3f times the reference", rate);
      Assertions.assertTrue(rate <= MEM_ACC_LIMIT_RATE, "Too many memory access instructions!");
    }
  }

  protected void runProg(Path input, Path output) {
    String[] args = {input.toString(), output.toString()};
    try {
      Files.deleteIfExists(output);
      RISCVHelper.handle(args);
      Assertions.assertTrue(Files.exists(output), "Failed to generate risc-v output file.");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  protected String runRARS(String path, String option) throws IOException, InterruptedException {
    Process process = new ProcessBuilder(
        "java",
        "-jar",
        "src/test/tools/rars.jar",
        path,
        option
    ).start();
    process.waitFor();
    String errMsg = new String(process.getErrorStream().readAllBytes());
    Assertions.assertTrue(errMsg.isEmpty(), errMsg);
    return new String(process.getInputStream().readAllBytes());
  }

  protected int getRetVal(Path path) throws IOException, InterruptedException {
    String output = runRARS(path.toString(), "a0").trim();
    Matcher matcher = Pattern.compile(A0_OUTPUT).matcher(output);
    Assertions.assertTrue(matcher.matches(),
        "There is something wrong with file: " + path);
    return Integer.parseUnsignedInt(matcher.group(1), 16);
  }

  protected static class MemAccInfo {
    public final int inst;
    public final int load;
    public final int store;

    public MemAccInfo(int inst, int load, int store) {
      this.inst = inst;
      this.load = load;
      this.store = store;
    }
  }

  protected MemAccInfo getMemAccInfo(Path path) throws IOException, InterruptedException {
    String output = runRARS(path.toString(), "ic").trim();
    Matcher matcher = Pattern.compile(IC_OUTPUT).matcher(output);
    Assertions.assertTrue(matcher.matches(),
        "There is something wrong with file: " + path);
    int inst = Integer.parseUnsignedInt(matcher.group(1));
    int load = Integer.parseUnsignedInt(matcher.group(2));
    int store = Integer.parseUnsignedInt(matcher.group(3));
    return new MemAccInfo(inst, load, store);
  }

  protected abstract void check(Path output, Path refer) throws Exception;

  @TestMethod
  public void testCase(Path input) {
    try {
      String fileName = input.getFileName().toString().replace(".sy", ".s");
      Path output = OUTPUT_DIR.resolve(fileName);
      Path refer = input.resolveSibling(fileName);
      runProg(input, output);
      check(output, refer);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
