package lab4;

import org.llvm4j.llvm4j.Value;

import java.util.HashMap;
import java.util.Map;

public class Scope {
  private final Map<String, Value> symbolTable = new HashMap<>();
  private final Scope enclosingScope;

  public Scope(Scope enclosingScope) {
    this.enclosingScope = enclosingScope;
  }

  public Scope getEnclosingScope() {
    return enclosingScope;
  }

  public boolean isGlobalScope() {
    return enclosingScope == null;
  }

  public boolean defined(String name) {
    return symbolTable.containsKey(name);
  }

  public void define(String name, Value value) {
    if (!defined(name)) {
      symbolTable.put(name, value);
    } else {
      throw new RuntimeException("redefined symbol: " + name);
    }
  }

  public Value resolve(String name) {
    Value value = symbolTable.get(name);
    if (value != null) {
      return value;
    }

    if (enclosingScope != null) {
      return enclosingScope.resolve(name);
    }

    return null;
  }
}
