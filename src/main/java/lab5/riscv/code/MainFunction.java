package lab5.riscv.code;

import lab5.riscv.register.Register;

public class MainFunction extends Function {

  public MainFunction(int space) {
    super("main", space);
  }

  @Override
  public void ret() {
    buildEpilogue();
    builder.positionAfter(this);
    builder.buildLi(Register.A7, 93);
    builder.buildEcall();
  }
}
