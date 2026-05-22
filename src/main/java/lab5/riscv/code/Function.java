package lab5.riscv.code;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.register.Register;

public class Function extends CodeBlock {
  private final int space;
  protected final RISCVBuilder builder = new RISCVBuilder();

  public Function(String name, int space) {
    buffer.add(name + ":");
    buildPrologue(space);
    this.space = space;
  }

  public void addBasicBlock(BasicBlock block) {
    buffer.add(block.getCode());
  }

  public void ret() {
    buildEpilogue();
    buffer.add("ret");
  }

  protected void buildPrologue(int space) {
    builder.positionAfter(this);
    builder.buildAddi(Register.SP, Register.SP, -space);
  }

  protected void buildEpilogue() {
    builder.positionAfter(this);
    builder.buildAddi(Register.SP, Register.SP, -space);
  }
}
