package lab2;

import common.SysYErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

public class SysYParserErrorListener extends SysYErrorListener {
  @Override
  public void syntaxError(Recognizer<?, ?> recognizer,
                          Object offendingSymbol,
                          int line,
                          int charPositionInLine,
                          String msg,
                          RecognitionException e) {
    error = true;
    errorMsgs.add(String.format(ERROR_MSG_FMT,
        "B",
        line,
        msg));
  }
}
