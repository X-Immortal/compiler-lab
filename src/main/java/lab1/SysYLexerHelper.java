package lab1;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;

import java.io.IOException;
import java.util.List;

public class SysYLexerHelper {
  private SysYLexerHelper() {
  }

  public static void lexicalAnalysis(String[] args) throws IOException {
    if (args.length != 1) {
      System.err.println("input path is required");
      System.exit(1);
    }

    CharStream input = CharStreams.fromFileName(args[0]);
    SysYLexer lexer = new SysYLexer(input);

    SysYLexerErrorListener errorListener = new SysYLexerErrorListener();
    lexer.removeErrorListeners();
    lexer.addErrorListener(errorListener);

    List<? extends Token> tokens = lexer.getAllTokens();
    if (errorListener.hasError()) {
      System.err.println(errorListener.getErrorMsg());
    } else {
      printTokensInformation(tokens);
    }
  }

  private static void printTokensInformation(List<? extends Token> tokens) {
    for (Token token : tokens) {
      System.err.printf("%s %s at Line %d.%s",
          getTokenType(token),
          getTokenText(token),
          token.getLine(),
          System.lineSeparator());
    }
  }

  private static String getTokenText(Token token) {
    switch (token.getType()) {
      case SysYLexer.OCTONARY_CONST:
        return String.valueOf(Integer.parseInt(token.getText(), 8));
      case SysYLexer.HEX_CONST:
        return String.valueOf(Integer.parseInt(token.getText().substring(2), 16));
      default:
        return token.getText();
    }
  }

  private static String getTokenType(Token token) {
    int typeId = token.getType();
    switch (typeId) {
      case SysYLexer.DECIMAL_CONST:
      case SysYLexer.OCTONARY_CONST:
      case SysYLexer.HEX_CONST:
        return "INTEGER_CONST";
      default:
        return SysYLexer.VOCABULARY.getSymbolicName(typeId);
    }
  }
}
