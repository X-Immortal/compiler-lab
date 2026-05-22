package lab5.riscv.code;

import java.util.StringJoiner;

public abstract class CodeBlock {
  protected final StringJoiner buffer = new StringJoiner(System.lineSeparator());

  public void addInstruction(String inst) {
    buffer.add("  " + inst);
  }

  public String getCode() {
    return buffer.toString();
  }
}
