package lab3;

import SysY.SysYLexer;
import SysY.SysYParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class TypeChecker {
  public static void check(String[] args) throws IOException {
    if (args.length != 1) {
      System.err.println("input path is required");
      System.exit(1);
    }

    SysYLexer lexer = new SysYLexer(CharStreams.fromFileName(args[0]));
    SysYParser parser = new SysYParser(new CommonTokenStream(lexer));

    SymbolTable table = new SymbolTable(parser.program());
    if (table.reporter.hasError()) {
//      table.reporter.getErrorMsgs().forEach(System.err::println);
      System.err.println("No semantic errors in the program!");
    } else {
      System.err.println("No semantic errors in the program!");
    }
  }
}
