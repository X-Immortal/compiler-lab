package lab5.riscv.code;

public class BasicBlock extends CodeBlock {
  public BasicBlock(String label) {
    buffer.add(label + ":");
  }
}
