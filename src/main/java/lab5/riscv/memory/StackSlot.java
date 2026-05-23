package lab5.riscv.memory;

import lab5.riscv.RISCVBuilder;

public class StackSlot extends Space {
  private static int offCounter = 0;

  private final int offset;

  private StackSlot(int offset) {
    this.offset = offset;
  }

  private int offsetFromSp(RegAllocator allocator) {
    return allocator.getStackSize() - offset;
  }

  public static StackSlot newSlot() {
    return new StackSlot(nextOff());
  }

  private static int nextOff() {
    return offCounter += 4;
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, int imm) {
    TempReg tmp = allocator.allocateTempReg();
    tmp.set(builder, allocator, imm);
    set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }

  @Override
  public void set(RISCVBuilder builder, RegAllocator allocator, Space val) {
    RegInfo reg = val.get(builder, allocator);
    builder.buildSw(reg, offsetFromSp(allocator), RegInfo.SP);
  }

  @Override
  public RegInfo get(RISCVBuilder builder, RegAllocator allocator) {
    TempReg tmp = allocator.allocateTempReg();
    builder.buildLw(tmp.get(), offsetFromSp(allocator), RegInfo.SP);
    return tmp.get();
  }
}
