package lab4;

import SysY.SysYLexer;
import SysY.SysYParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class LLVMIRHelper {
  public static void handle(String[] args) throws IOException {
    if (args.length != 2) {
      System.err.println("input path is required");
      System.exit(1);
    }

    SysYLexer lexer = new SysYLexer(CharStreams.fromFileName(args[0]));
    SysYParser parser =new SysYParser(new CommonTokenStream(lexer));
    LLVMIRGenerator generator = new LLVMIRGenerator();
    generator.visit(parser.program());
    generator.dump(args[1]);
  }
}
