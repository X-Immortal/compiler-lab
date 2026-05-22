package lab5.riscv;

import lab5.riscv.code.Function;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.StringJoiner;

public class Module {
  private final StringJoiner dataSeg = new StringJoiner(System.lineSeparator());
  private final StringJoiner textSeg = new StringJoiner(System.lineSeparator());

  public Module() {
    dataSeg.add(".data");
    textSeg.add(".text");
    textSeg.add(".globl main");
  }

  public void addGlobalVar(String name, int initVal) {
    dataSeg.add(String.format("%s: .word %d", name, initVal));
  }

  public void addFunction(Function function) {
    textSeg.add(function.getCode());
  }

  public boolean hasGlobalVar() {
    return dataSeg.length() > ".data".length();
  }

  public String getCode() {
    StringJoiner codeBuf = new StringJoiner(System.lineSeparator());
    if (hasGlobalVar()) {
      codeBuf.add(dataSeg.toString());
    }
    codeBuf.add(textSeg.toString());
    return codeBuf.toString();
  }

  public void dump(String outputPath) {
    try {
      Path path = Path.of(outputPath);
      if (!Files.exists(path)) {
        Files.createFile(path);
      }
      Files.writeString(path, getCode());
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
