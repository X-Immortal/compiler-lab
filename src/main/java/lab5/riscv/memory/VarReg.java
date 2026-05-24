package lab5.riscv.memory;

import java.util.LinkedList;
import java.util.Queue;

public class VarReg extends Register {
  private static final Queue<VarReg> instances = new LinkedList<>();

  static {
    instances.offer(new VarReg(RegInfo.T3));
    instances.offer(new VarReg(RegInfo.T4));
    instances.offer(new VarReg(RegInfo.T5));
    instances.offer(new VarReg(RegInfo.T6));
    instances.offer(new VarReg(RegInfo.S0));
    instances.offer(new VarReg(RegInfo.S1));
    instances.offer(new VarReg(RegInfo.S2));
    instances.offer(new VarReg(RegInfo.S3));
    instances.offer(new VarReg(RegInfo.S4));
    instances.offer(new VarReg(RegInfo.S5));
    instances.offer(new VarReg(RegInfo.S6));
    instances.offer(new VarReg(RegInfo.S7));
    instances.offer(new VarReg(RegInfo.S8));
    instances.offer(new VarReg(RegInfo.S9));
    instances.offer(new VarReg(RegInfo.S10));
    instances.offer(new VarReg(RegInfo.S11));
//    instances.offer(new VarReg(RegInfo.A0));
//    instances.offer(new VarReg(RegInfo.A1));
    instances.offer(new VarReg(RegInfo.A2));
    instances.offer(new VarReg(RegInfo.A3));
    instances.offer(new VarReg(RegInfo.A4));
    instances.offer(new VarReg(RegInfo.A5));
    instances.offer(new VarReg(RegInfo.A6));
//    instances.offer(new VarReg(RegInfo.A7));
//    instances.offer(new VarReg(RegInfo.GP));
//    instances.offer(new VarReg(RegInfo.TP));
//    instances.offer(new VarReg(RegInfo.RA));
  }

  private VarReg(RegInfo reg) {
    super(reg);
  }

  public static Queue<VarReg> getInstances() {
    return new LinkedList<>(instances);
  }
}
