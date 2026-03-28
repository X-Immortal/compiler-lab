package lab1;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SysYLexerErrorListener extends BaseErrorListener {
  private boolean error = false;
  private static final String ERROR_MSG_FMT = "Error type %s at line %d: %s.";
  private String errorMsg = null;

  @Override
  public void syntaxError(Recognizer<?, ?> recognizer,
                          Object offendingSymbol,
                          int line,
                          int charPositionInLine,
                          String msg,
                          RecognitionException e) {
    error = true;
    errorMsg = String.format(ERROR_MSG_FMT,
        "A",
        line,
        String.format("Mysterious character \"%s\"", getUnrecognizedToken(msg)));
  }

  private static String getUnrecognizedToken(String msg) {
    Pattern pattern = Pattern.compile("token recognition error at: '(.+?)'");
    Matcher matcher = pattern.matcher(msg);
    return matcher.find() ? matcher.group(1) : "unknown";
  }

  public boolean hasError() {
    return error;
  }

  public String getErrorMsg() {
    return errorMsg;
  }
}
