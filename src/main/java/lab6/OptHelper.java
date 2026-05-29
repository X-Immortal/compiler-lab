package lab6;

import SysY.SysYLexer;
import SysY.SysYParser;
import lab4.LLVMIRGenerator;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class OptHelper {
  public static void handle(String[] args) throws IOException {
    if (args.length != 2) {
      System.err.println("input path is required");
      System.exit(1);
    }

    SysYLexer lexer = new SysYLexer(CharStreams.fromFileName(args[0]));
    SysYParser parser = new SysYParser(new CommonTokenStream(lexer));
    LLVMIRGenerator llvmGen = new LLVMIRGenerator(parser.program());
    LLVMIROptimizer opt = new LLVMIROptimizer(llvmGen.getMod());
    opt.dump(args[1]);
  }
}
