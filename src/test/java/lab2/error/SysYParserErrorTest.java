package lab2.error;

import lab2.SysYParserBaseTest;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SysYParserErrorTest extends SysYParserBaseTest {
  @Override
  protected void check(Path refer) throws IOException {
    try (Stream<String> stream = Files.lines(refer)) {
      List<String> expected =
          stream
              .map(this::prefixBeforeColon)
              .collect(Collectors.toList());
      String output = buf.toString();
      List<String> actual =
          output.lines()
              .map(this::prefixBeforeColon)
              .collect(Collectors.toList());
      Assertions.assertIterableEquals(expected, actual, output);
    }
  }

  private String prefixBeforeColon(String str) {
    int index = str.indexOf(':');
    Assertions.assertTrue(index >= 0, "Missing ':': " + str);
    return str.substring(0, index);
  }
}
