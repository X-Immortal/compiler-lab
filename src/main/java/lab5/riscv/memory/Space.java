package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;

public abstract class Space {
  public abstract void set(RISCVBuilder builder, RegAllocator allocator, int imm);

  public abstract void set(RISCVBuilder builder, RegAllocator allocator, Space val);

  public abstract RegInfo get(RISCVBuilder builder, RegAllocator allocator);
}
