package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.allocator.RegAllocator;

public abstract class Register implements Space {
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
    RegInfo valReg = val.get(builder, allocator, reg);
    if (valReg != reg) {
      builder.buildMv(reg, valReg);
    }
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator, RegInfo reg) {
    return get();
  }

  public RegInfo get() {
    return reg;
  }
}
