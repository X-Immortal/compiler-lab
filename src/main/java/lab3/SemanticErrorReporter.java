package lab3;

import java.util.ArrayList;
import java.util.List;

public class SemanticErrorReporter {
  private static final String ERROR_MSG_FMT = "Error type %d at Line %d: %s.";
  private final List<String> errorMsgs = new ArrayList<>();

  public static final ErrorType UNDEFINED_VAR = ErrorType.UNDEFINED_VAR;
  public static final ErrorType UNDEFINED_FUNC = ErrorType.UNDEFINED_FUNC;
  public static final ErrorType REDEFINED_VAR = ErrorType.REDEFINED_VAR;
  public static final ErrorType REDEFINED_FUNC = ErrorType.REDEFINED_FUNC;
  public static final ErrorType MISMATCHED_ASSIGN = ErrorType.MISMATCHED_ASSIGN;
  public static final ErrorType INVALID_OP = ErrorType.INVALID_OP;
  public static final ErrorType MISMATCHED_RET = ErrorType.MISMATCHED_RET;
  public static final ErrorType MISMATCHED_FUNC_PARAM = ErrorType.MISMATCHED_FUNC_PARAM;
  public static final ErrorType INVALID_BRACKT = ErrorType.INVALID_BRACKT;
  public static final ErrorType INVALID_FUNC_CALL = ErrorType.INVALID_FUNC_CALL;
  public static final ErrorType NOT_A_L_VAL = ErrorType.NOT_A_L_VAL;

  public enum ErrorType {
    UNDEFINED_VAR {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Undefined variable: " + content);
      }
    },

    UNDEFINED_FUNC {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Undefined function: " + content);
      }
    },

    REDEFINED_VAR {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Redefined variable: " + content);
      }
    },

    REDEFINED_FUNC {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Redefined function: " + content);
      }
    },

    MISMATCHED_ASSIGN {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            content + " mismatched for assignment");
      }
    },

    INVALID_OP {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            content + " mismatched for operands");
      }
    },

    MISMATCHED_RET {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            content + " mismatched for return");
      }
    },

    MISMATCHED_FUNC_PARAM {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Function is not applicable for arguments");
      }
    },

    INVALID_BRACKT {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Not an array: " + content);
      }
    },

    INVALID_FUNC_CALL {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "Not a function: " + content);
      }
    },

    NOT_A_L_VAL {
      @Override
      String report(int lineNo, String content) {
        return String.format(ERROR_MSG_FMT,
            this.ordinal() + 1,
            lineNo,
            "The left-hand side of an assignment must be a variable");
      }
    };

    abstract String report(int lineNo, String content);
  }

  public void report(ErrorType type, int lineNo, String content) {
    errorMsgs.add(type.report(lineNo, content));
  }

  public boolean hasError() {
    return !errorMsgs.isEmpty();
  }

  public List<String> getErrorMsgs() {
    return errorMsgs;
  }
}
