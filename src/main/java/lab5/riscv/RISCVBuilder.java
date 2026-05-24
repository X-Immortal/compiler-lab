package lab5.riscv;

import lab5.riscv.code.CodeBlock;
import lab5.riscv.memory.RegInfo;

public class RISCVBuilder {
  CodeBlock block;

  public void positionAfter(CodeBlock block) {
    this.block = block;
  }

  public void buildLw(RegInfo rd, int imm, RegInfo rs1) {
    block.addInstruction(String.format("lw %s, %d(%s)", rd.getName(), imm, rs1.getName()));
  }

  public void buildSw(RegInfo rs2, int imm, RegInfo rs1) {
    block.addInstruction(String.format("sw %s, %d(%s)", rs2.getName(), imm, rs1.getName()));
  }

  public void buildJ(String label) {
    block.addInstruction(String.format("j %s", label));
  }

  public void buildBnez(RegInfo rs, String label) {
    block.addInstruction(String.format("bnez %s, %s", rs.getName(), label));
  }

  public void buildAddi(RegInfo rd, RegInfo rs1, int imm) {
    block.addInstruction(String.format("addi %s, %s, %d", rd.getName(), rs1.getName(), imm));
  }

  public void buildAdd(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("add %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildSub(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("sub %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildMul(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("mul %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildDiv(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("div %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildRem(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("rem %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildSlt(RegInfo rd, RegInfo rs1, RegInfo rs2) {
    block.addInstruction(String.format("slt %s, %s, %s", rd.getName(), rs1.getName(), rs2.getName()));
  }

  public void buildSeqz(RegInfo rd, RegInfo rs) {
    block.addInstruction(String.format("seqz %s, %s", rd.getName(), rs.getName()));
  }

  public void buildSnez(RegInfo rd, RegInfo rs) {
    block.addInstruction(String.format("snez %s, %s", rd.getName(), rs.getName()));
  }

  public void buildLi(RegInfo rd, int imm) {
    block.addInstruction(String.format("li %s, %d", rd.getName(), imm));
  }

  public void buildLa(RegInfo rd, String symbol) {
    block.addInstruction(String.format("la %s, %s", rd.getName(), symbol));
  }

  public void buildMv(RegInfo rd, RegInfo rs) {
    block.addInstruction(String.format("mv %s, %s", rd.getName(), rs.getName()));
  }

  public void buildEcall() {
    block.addInstruction("ecall");
  }
}
