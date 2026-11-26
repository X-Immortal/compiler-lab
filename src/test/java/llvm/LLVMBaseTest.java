package llvm;

import common.BaseTest;
import common.TestMethod;
import org.antlr.v4.runtime.misc.Pair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class LLVMBaseTest extends BaseTest {
  @BeforeAll
  public void buildOutputDir() throws IOException {
    Files.createDirectories(OUTPUT_DIR);
  }

  @BeforeAll
  public void checkLli() throws IOException, InterruptedException {
    Process process = new ProcessBuilder("which", "lli").start();
    Assertions.assertEquals(0, process.waitFor(),
        "Could not find lli. Use \"sudo apt update; sudo apt install llvm\" to install lli and try again.");
  }

  protected abstract void run(String[] args) throws IOException;

  protected void runProg(Path input, Path output) throws IOException {
    String[] args = {input.toString(), output.toString()};
    Files.deleteIfExists(output);
    run(args);
    Assertions.assertTrue(Files.exists(output), "Failed to generate llvm-ir output file.");
  }

  protected void checkResult(Path output, Path refer) throws IOException, InterruptedException {
    Pair<Integer, String> expected = runLLVM(refer.toString());
    Pair<Integer, String> actual = runLLVM(output.toString());
    Assertions.assertTrue(expected.b.isEmpty(),
        "There is something wrong with the reference output:\n" + expected.b);
    Assertions.assertTrue(actual.b.isEmpty(), actual.b);
    Assertions.assertEquals(expected.a, actual.a);
  }

  protected Pair<Integer, String> runLLVM(String path) throws IOException, InterruptedException {
    Process process = new ProcessBuilder("lli", path).start();
    return new Pair<>(process.waitFor(), new String(process.getErrorStream().readAllBytes()));
  }

  protected abstract void check(Path output, Path refer) throws IOException, InterruptedException;

  @TestMethod
  public void testCase(Path input) {
    try {
      String fileName = input.getFileName().toString().replace(".sy", ".ll");
      Path output = OUTPUT_DIR.resolve(fileName);
      Path refer = input.resolveSibling(fileName);
      runProg(input, output);
      check(output, refer);
    } catch (IOException | InterruptedException e) {
      throw new RuntimeException(e);
    }
  }
}
