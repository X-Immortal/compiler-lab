package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.allocator.RegAllocator;

public interface Space {
  void set(RISCVBuilder builder, RegAllocator allocator, int imm);

  void set(RISCVBuilder builder, RegAllocator allocator, Space val);

  RegInfo get(RISCVBuilder builder, RegAllocator allocator, RegInfo reg);
}
