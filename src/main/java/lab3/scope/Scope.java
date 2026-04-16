package lab3.scope;

import lab3.type.Type;

import java.util.HashMap;
import java.util.Map;

public class Scope {
  private final Map<String, Type> symbolTable = new HashMap<>();
  private final Scope enclosingScope;

  public Scope(Scope enclosingScope) {
    this.enclosingScope = enclosingScope;
  }

  public Scope getEnclosingScope() {
    return enclosingScope;
  }

  public boolean defined(String name) {
    return symbolTable.containsKey(name);
  }

  public void define(String name, Type type) {
    if (!defined(name)) {
      symbolTable.put(name, type);
    }
  }

  public Type resolve(String name) {
    Type type = symbolTable.get(name);
    if (type != null) {
      return type;
    }

    if (enclosingScope != null) {
      return enclosingScope.resolve(name);
    }

    return null;
  }
}
