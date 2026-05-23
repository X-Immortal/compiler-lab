package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;

import java.util.HashMap;
import java.util.Map;

public class TempReg extends Space {
  private static final Map<RegInfo, TempReg> instances = new HashMap<>();

  static {
    instances.put(RegInfo.T0, new TempReg(RegInfo.T0));
    instances.put(RegInfo.T1, new TempReg(RegInfo.T1));
  }

  private final RegInfo reg;

  private TempReg(RegInfo reg) {
    this.reg = reg;
  }

  public static TempReg getInstance(RegInfo reg) {
    return instances.get(reg);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, int imm) {
    builder.buildLi(reg, imm);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    throw new RuntimeException("not implemented");
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator) {
    return get();
  }

  public RegInfo get() {
    return reg;
  }
}
