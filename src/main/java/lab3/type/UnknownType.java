package lab3.type;

public class UnknownType extends Type {
  public static final UnknownType instance = new UnknownType();

  private UnknownType() {
  }

  @Override
  public boolean equals(Object obj) {
    return false;
  }
}
