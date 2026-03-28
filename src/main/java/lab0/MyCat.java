package lab0;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyCat {
  private MyCat() {
  }

  public static void cat(String[] args) {
    if (args.length == 0) {
      System.exit(1);
    }

    try {
      System.out.println(Files.readString(Path.of(args[0])));
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
