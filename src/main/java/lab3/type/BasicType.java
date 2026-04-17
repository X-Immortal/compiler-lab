package lab3.type;

import java.util.Objects;

public class BasicType extends Type {
  private final String typeName;
  public static final BasicType INT = new BasicType("int");
  public static final BasicType VOID = new BasicType("void");

  private BasicType(String typeName) {
    this.typeName = typeName;
  }

  @Override
  public boolean equals(Object o) {
//    if (o instanceof UnknownType) return true;
    if (!(o instanceof BasicType)) return false;
    BasicType basicType = (BasicType) o;
    return Objects.equals(typeName, basicType.typeName);
  }
}
