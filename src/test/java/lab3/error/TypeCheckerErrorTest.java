package lab3.error;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import lab3.TypeCheckerBaseTest;
import org.antlr.v4.runtime.misc.Pair;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TypeCheckerErrorTest extends TypeCheckerBaseTest {
  @Override
  protected void check(Path refer) throws IOException {
    try (Stream<String> stream = Files.lines(refer)) {
      Map<Integer, List<Pair<Integer, Integer>>> expected = stream
          .map(this::prefixBeforeColon)
          .map(this::extract)
          .collect(Collectors.groupingBy(pair -> pair.b));
      Multiset<Pair<Integer, Integer>> expectedSameSet = HashMultiset.create();
      Set<Integer> anySetLines = new HashSet<>();
      Multiset<Pair<Integer, Integer>> expectedAnySet = HashMultiset.create();
      expected.forEach((lineNo, list) -> {
        Map<Integer, List<Pair<Integer, Integer>>> types =
            list.stream()
                .collect(Collectors.groupingBy(pair -> pair.a));
        if (types.size() > 1) {
          anySetLines.add(lineNo);
          expectedAnySet.addAll(list);
        } else {
          expectedSameSet.addAll(list);
        }
      });

      String output = buf.toString();

      Map<Integer, List<Pair<Integer, Integer>>> actual = output.lines()
          .map(this::prefixBeforeColon)
          .map(this::extract)
          .collect(Collectors.groupingBy(pair -> pair.b));
      Multiset<Pair<Integer, Integer>> actualSameSet = HashMultiset.create();
      Multiset<Pair<Integer, Integer>> actualAnySet = HashMultiset.create();
      actual.forEach((lineNo, list) -> {
        if (anySetLines.contains(lineNo)) {
          actualAnySet.addAll(list);
        } else {
          actualSameSet.addAll(list);
        }
      });

      Assertions.assertEquals(expectedSameSet, actualSameSet, output);
      Assertions.assertTrue(Multisets.containsOccurrences(expectedAnySet, actualAnySet), output);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private String prefixBeforeColon(String str) {
    int index = str.indexOf(':');
    index = index >= 0 ? index : str.length();
    return str.substring(0, index);
  }

  private Pair<Integer, Integer> extract(String str) {
    Pattern pattern = Pattern.compile("Error type (\\d+) at Line (\\d+)");
    Matcher matcher = pattern.matcher(str);
    Assertions.assertTrue(matcher.matches(), "Output format error: " + str);
    return new Pair<>(
        Integer.parseInt(matcher.group(1)),
        Integer.parseInt(matcher.group(2)));
  }
}
