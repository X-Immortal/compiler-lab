package lab1;

import common.SysYErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SysYLexerErrorListener extends SysYErrorListener {
  @Override
  public void syntaxError(Recognizer<?, ?> recognizer,
                          Object offendingSymbol,
                          int line,
                          int charPositionInLine,
                          String msg,
                          RecognitionException e) {
    error = true;
    errorMsgs.add(String.format(ERROR_MSG_FMT,
        "A",
        line,
        String.format("Mysterious character \"%s\"", getUnrecognizedToken(msg))));
  }

  private static String getUnrecognizedToken(String msg) {
    Pattern pattern = Pattern.compile("token recognition error at: '(.+?)'");
    Matcher matcher = pattern.matcher(msg);
    return matcher.find() ? matcher.group(1) : "unknown";
  }
}
