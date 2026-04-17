package lab3.type;

import java.util.Objects;

public class ArrayType extends Type {
  private final Type elementType;
  public static final ArrayType defaultInstance = new ArrayType(BasicType.INT);

  public ArrayType(Type elementType) {
    this.elementType = elementType;
  }

  public Type getElementType() {
    return elementType;
  }

  @Override
  public boolean equals(Object o) {
//    if (o instanceof UnknownType) return true;
    if (!(o instanceof ArrayType)) return false;
    ArrayType arrayType = (ArrayType) o;
    return Objects.equals(elementType, arrayType.elementType);
  }
}
