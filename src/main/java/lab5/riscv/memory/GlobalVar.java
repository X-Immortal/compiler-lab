package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.allocator.RegAllocator;

public class GlobalVar implements Space {
  private final String name;

  public GlobalVar(String name) {
    this.name = name;
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, int imm) {
    TempReg immTmp = allocator.allocateTempReg();
    immTmp.set(builder, allocator, imm);
    set(builder, allocator, immTmp);
    allocator.releaseTempReg(immTmp);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    TempReg varTmp = allocator.allocateTempReg();
    RegInfo varReg = varTmp.get();
    RegInfo valReg = val.get(builder, allocator, null);
    builder.buildLa(varReg, name);
    builder.buildSw(valReg, 0, varReg);
    allocator.releaseTempReg(varTmp);
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator, RegInfo reg) {
    if (reg == null) {
      reg = allocator.allocateTempReg().get();
    }
    builder.buildLa(reg, name);
    builder.buildLw(reg, 0, reg);
    return reg;
  }
}
