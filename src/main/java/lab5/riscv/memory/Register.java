package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;

public class Register extends Space {
  private final RegInfo reg;

  public Register(RegInfo reg) {
    this.reg = reg;
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, int imm) {
    throw new RuntimeException("not implemented");
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    throw new RuntimeException("not implemented");
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator) {
    throw new RuntimeException("not implemented");
  }
}
