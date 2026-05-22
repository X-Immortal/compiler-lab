package lab5.riscv;

import lab5.riscv.code.CodeBlock;
import lab5.riscv.register.Register;

public class RISCVBuilder {
  CodeBlock block;

  public void positionAfter(CodeBlock block) {
    this.block = block;
  }

  public void buildLw(Register rd, int imm, Register rs1) {
    block.addInstruction(String.format("lw %s, %d(%s)", rd.getName(), imm, rs1.getName()));
  }

  public void buildSw(Register rs2, int imm, Register rs1) {
    block.addInstruction(String.format("sw %s, %d(%s)", rs2.getName(), imm, rs1.getName()));
  }

  public void buildJ(String label) {
    block.addInstruction(String.format("j %s", label));
  }

  public void buildAddi(Register rd, Register rs1, int imm) {
    block.addInstruction(String.format("addi %s, %s, %d", rd.getName(), rs1.getName(), imm));
  }

  public void buildAdd(Register rd, Register rs1, Register rs2) {
    block.addInstruction(String.format("add %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildSub(Register rd, Register rs1, Register rs2) {
    block.addInstruction(String.format("sub %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildLi(Register register, int imm) {
    block.addInstruction(String.format("li %s, %d", register.getName(), imm));
  }

  public void buildEcall() {
    block.addInstruction("ecall");
  }
}
