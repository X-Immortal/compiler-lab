package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.allocator.RegAllocator;

import java.util.LinkedList;
import java.util.Queue;

public class TempReg extends Register {
  private static final Queue<TempReg> instances = new LinkedList<>();

  static {
    instances.offer(new TempReg(RegInfo.T0));
    instances.offer(new TempReg(RegInfo.T1));
    instances.offer(new TempReg(RegInfo.T2));
  }

  private TempReg(RegInfo reg) {
    super(reg);
  }

  public static Queue<TempReg> getInstances() {
    return new LinkedList<>(instances);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    throw new RuntimeException("not implemented");
  }
}
