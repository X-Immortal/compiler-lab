package common;

import org.junit.jupiter.api.TestInstance;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
  private static final Path BASE_TEST_DIR = Path.of("src/test/");
  private static final Path BASE_CASE_DIR = BASE_TEST_DIR.resolve("test-sets");
  private static final Path BASE_OUTPUT_DIR = BASE_TEST_DIR.resolve("output");

  protected final Path OUTPUT_DIR = getOutputDir();
  protected final Path CASE_DIR = getCaseDir();

  protected String getClassPath() {
    return this.getClass().getPackageName().replaceAll("\\.", "/");
  }

  protected Path getCaseDir() {
    return BASE_CASE_DIR.resolve(getClassPath());
  }

  protected Path getOutputDir() {
    return BASE_OUTPUT_DIR.resolve(getClassPath());
  }

  public Stream<Path> listCases() throws IOException {
    String testCase = System.getProperty("case");
    return Files.list(CASE_DIR)
        .filter(Files::isRegularFile)
        .filter(path -> path.getFileName().toString().endsWith(".sy"))
        .filter(path -> testCase == null || path.getFileName().toString().equals(testCase))
        .sorted();
  }
}
