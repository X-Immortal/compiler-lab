package lab0;

import org.junit.jupiter.api.Test;

public class CatTest {
  @Test
  public void catTest() {
    String[] args = {"./src/test/test-sets/lab0/hello.txt"};
    MyCat.cat(args);
  }
}
