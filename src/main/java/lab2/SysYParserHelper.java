package lab2;

import SysY.SysYLexer;
import SysY.SysYParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;

public class SysYParserHelper {
  public static void handle(String[] args) throws IOException {
    if (args.length != 1) {
      System.err.println("input path is required");
      System.exit(1);
    }

    CharStream input = CharStreams.fromFileName(args[0]);
    SysYLexer lexer = new SysYLexer(input);
    SysYParser parser = new SysYParser(new CommonTokenStream(lexer));

    SysYParserErrorListener errorListener = new SysYParserErrorListener();
    parser.removeErrorListeners();
    parser.addErrorListener(errorListener);

    ParseTree tree = parser.program();
    if (errorListener.hasError()) {
      printErrorMessages(errorListener);
    } else {
      SysYCodeFormatter formatter = new SysYCodeFormatter(tree);
      System.out.println(formatter.getFormattedCode());
    }
  }

  private static void printErrorMessages(SysYParserErrorListener errorListener) {
    for (String errorMsg : errorListener.getErrorMsgs()) {
      System.out.println(errorMsg);
    }
  }
}
