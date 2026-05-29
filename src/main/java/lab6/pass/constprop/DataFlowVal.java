package lab6.pass.constprop;

import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.Objects;

public class DataFlowVal {
  public enum ValType {
    UNDEF, CONST, NAC,
  }

  public static final ValType UNDEF = ValType.UNDEF;
  public static final ValType CONST = ValType.CONST;
  public static final ValType NAC = ValType.NAC;

  private static final DataFlowVal UNDEF_INSTANCE = new DataFlowVal(UNDEF);
  private static final DataFlowVal NAC_INSTANCE = new DataFlowVal(NAC);

  private final ValType type;
  private final long constVal;

  private DataFlowVal(ValType type) {
    this.type = type;
    this.constVal = Long.MIN_VALUE;
  }

  private DataFlowVal(ValType type, long constVal) {
    this.type = type;
    this.constVal = constVal;
  }

  public static DataFlowVal getConst(LLVMValueRef constVal) {
    return new DataFlowVal(CONST, LLVM.LLVMConstIntGetSExtValue(constVal));
  }

  public static DataFlowVal getConst(long constVal) {
    return new DataFlowVal(CONST, constVal);
  }

  public static DataFlowVal getUndef() {
    return UNDEF_INSTANCE;
  }

  public static DataFlowVal getNAC() {
    return NAC_INSTANCE;
  }

  public ValType getType() {
    return type;
  }

  public long getConstVal() {
    if (type != CONST) {
     throw new RuntimeException("should not invoke this method");
    }
    return constVal;
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof DataFlowVal)) return false;
    DataFlowVal that = (DataFlowVal) o;
    return type == that.type && constVal == that.constVal;
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, constVal);
  }
}
