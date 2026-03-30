package common;

import org.antlr.v4.runtime.BaseErrorListener;

import java.util.ArrayList;
import java.util.List;

public abstract class SysYErrorListener extends BaseErrorListener {
  protected boolean error = false;
  protected static final String ERROR_MSG_FMT = "Error type %s at Line %d: %s.";
  protected final List<String> errorMsgs = new ArrayList<>();

  public boolean hasError() {
    return error;
  }

  public List<String> getErrorMsgs() {
    return errorMsgs;
  }
}
