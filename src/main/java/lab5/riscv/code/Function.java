package lab5.riscv.code;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.RegInfo;

public class Function extends CodeBlock {
  private final int space;
  protected final RISCVBuilder builder = new RISCVBuilder();

  public Function(String name, int space) {
    this.space = space;
    buffer.add(name + ":");
    buildPrologue();
  }

  public void addBasicBlock(BasicBlock block) {
    buffer.add(block.getCode());
  }

  public void ret() {
    buildEpilogue();
    buffer.add("ret");
  }

  protected void buildPrologue() {
    builder.positionAfter(this);
    builder.buildAddi(RegInfo.SP, RegInfo.SP, -space);
  }

  protected void buildEpilogue() {
    builder.positionAfter(this);
    builder.buildAddi(RegInfo.SP, RegInfo.SP, space);
  }
}
