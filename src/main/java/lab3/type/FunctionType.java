package lab3.type;

import java.util.List;
import java.util.Objects;

public class FunctionType extends Type {
  private final List<Type> paramsType;
  private final Type retType;

  public FunctionType(List<Type> paramsType, Type retType) {
    this.paramsType = paramsType;
    this.retType = retType;
  }

  public List<Type> getParamsType() {
    return paramsType;
  }

  public Type getRetType() {
    return retType;
  }

  @Override
  public boolean equals(Object o) {
//    if (o instanceof UnknownType) return true;
    if (!(o instanceof FunctionType)) return false;
    FunctionType that = (FunctionType) o;
    return Objects.equals(paramsType, that.paramsType) && Objects.equals(retType, that.retType);
  }
}
