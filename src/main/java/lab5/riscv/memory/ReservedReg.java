package lab5.riscv.memory;

import java.util.HashMap;
import java.util.Map;

public class ReservedReg extends Register {
  private static final Map<RegInfo, ReservedReg> instances = new HashMap<>();

  static {
    instances.put(RegInfo.A0, new ReservedReg(RegInfo.A0));
    instances.put(RegInfo.SP, new ReservedReg(RegInfo.SP));
  }

  private ReservedReg(RegInfo reg) {
    super(reg);
  }

  public static ReservedReg getInstance(RegInfo reg) {
    return instances.get(reg);
  }
}
