package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.allocator.RegAllocator;

public abstract class Register extends Space {
  protected final RegInfo reg;

  public Register(RegInfo reg) {
    this.reg = reg;
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, int imm) {
    builder.buildLi(reg, imm);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    val.get(builder, allocator, reg);
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator, RegInfo reg) {
    if (reg == null) {
      return get();
    } else {
      builder.buildMv(reg, this.reg);
      return reg;
    }
  }

  public RegInfo get() {
    return reg;
  }
}
