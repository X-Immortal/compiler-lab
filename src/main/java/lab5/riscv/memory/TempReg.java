package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;

import java.util.LinkedList;
import java.util.Queue;

public class TempReg extends Space {
  private static final Queue<TempReg> instances = new LinkedList<>();

  static {
    instances.offer(new TempReg(RegInfo.T0));
    instances.offer(new TempReg(RegInfo.T1));
    instances.offer(new TempReg(RegInfo.T2));
  }

  private final RegInfo reg;

  private TempReg(RegInfo reg) {
    this.reg = reg;
  }

  public static Queue<TempReg> getInstances() {
    return new LinkedList<>(instances);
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
