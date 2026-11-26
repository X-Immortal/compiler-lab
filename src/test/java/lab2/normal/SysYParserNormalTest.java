package lab2.normal;

import lab2.SysYParserBaseTest;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SysYParserNormalTest extends SysYParserBaseTest {
  @Override
  protected void check(Path refer) throws IOException {
    try (Stream<String> stream = Files.lines(refer)) {
      List<String> expected = stream.collect(Collectors.toList());
      String output = buf.toString();
      List<String> actual = output.lines().collect(Collectors.toList());
      Assertions.assertIterableEquals(expected, actual, output);
    }
  }
}
