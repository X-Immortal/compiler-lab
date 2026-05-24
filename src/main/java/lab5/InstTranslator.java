package lab5;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.RegAllocator;
import lab5.riscv.memory.RegInfo;
import lab5.riscv.memory.Space;
import lab5.riscv.memory.TempReg;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

public class InstTranslator {
  private final RISCVBuilder builder;
  private final RegAllocator allocator;

  public InstTranslator(RISCVBuilder builder, RegAllocator allocator) {
    this.builder = builder;
    this.allocator = allocator;
  }

  public void handleRet(LLVMValueRef inst) {
    LLVMValueRef retVal = LLVM.LLVMGetOperand(inst, 0);
    if (LLVM.LLVMIsAConstantInt(retVal) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(retVal);
      builder.buildLi(RegInfo.A0, imm);
    } else {
      Space retSpace = allocator.allocate(retVal);
      builder.buildMv(RegInfo.A0, retSpace.get(builder, allocator));
    }
  }

  public void handleAlloca(LLVMValueRef inst) {
    LLVMValueRef var = LLVM.LLVMGetOperand(inst, 0);
    allocator.allocate(var);
  }

  public void handleStore(LLVMValueRef inst) {
    LLVMValueRef val = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef var = LLVM.LLVMGetOperand(inst, 1);
    if (LLVM.LLVMIsAGlobalVariable(var) != null) {
      String varName = LLVM.LLVMGetValueName(var).getString();
      RegInfo varReg = allocator.allocateTempReg().get();
      builder.buildLa(varReg, varName);

      RegInfo valReg;
      if (LLVM.LLVMIsAConstantInt(val) != null) {
        int imm = (int) LLVM.LLVMConstIntGetSExtValue(val);
        TempReg valSpace = allocator.allocateTempReg();
        valSpace.set(builder, allocator, imm);
        valReg = valSpace.get();
      } else {
        valReg = allocator.allocate(val).get(builder, allocator);
      }

      builder.buildSw(valReg, 0, varReg);
    } else {
      Space varSpace = allocator.allocate(var);
      if (LLVM.LLVMIsAConstantInt(val) != null) {
        int imm = (int) LLVM.LLVMConstIntGetSExtValue(val);
        varSpace.set(builder, allocator, imm);
      } else {
        Space valSpace = allocator.allocate(val);
        varSpace.set(builder, allocator, valSpace);
      }
    }
  }

  public void handleLoad(LLVMValueRef inst) {
    LLVMValueRef val = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef var = LLVM.LLVMGetOperand(inst, 1);
    if (LLVM.LLVMIsAGlobalVariable(var) != null) {
      String varName = LLVM.LLVMGetValueName(var).getString();
      Space valSpace = allocator.allocate(val);
      RegInfo valReg = valSpace.get(builder, allocator);
      builder.buildLa(valReg, varName);
      builder.buildLw(valReg, 0, valReg);
    } else {
      Space varSpace = allocator.allocate(var);
      Space valSpace = allocator.allocate(val);
      valSpace.set(builder, allocator, varSpace);
    }
  }

  public void handleAdd(LLVMValueRef inst) {
    LLVMValueRef result = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef op1 = LLVM.LLVMGetOperand(inst, 1);
    LLVMValueRef op2 = LLVM.LLVMGetOperand(inst, 2);
    Space resSpace = allocator.allocate(result);
    if (LLVM.LLVMIsAConstantInt(op1) != null) {
      handleAddi(op2, op1, resSpace);
    } else if (LLVM.LLVMIsAConstantInt(op2) != null) {
      handleAddi(op1, op2, resSpace);
    } else {
      handleAdd(op1, op2, resSpace);
    }
  }

  private void handleAdd(LLVMValueRef op1, LLVMValueRef op2, Space resSpace) {
    TempReg tmp = allocator.allocateTempReg();
    RegInfo tmpReg = tmp.get();
    RegInfo op1Reg = allocator.allocate(op1).get(builder, allocator);
    RegInfo op2Reg = allocator.allocate(op2).get(builder, allocator);
    builder.buildAdd(tmpReg, op1Reg, op2Reg);
    resSpace.set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }

  private void handleAddi(LLVMValueRef op1, LLVMValueRef op2, Space resSpace) {
    int imm = (int) LLVM.LLVMConstIntGetSExtValue(op2);
    TempReg tmp = allocator.allocateTempReg();
    RegInfo tmpReg = tmp.get();
    RegInfo op1Reg = allocator.allocate(op1).get(builder, allocator);
    builder.buildAddi(tmpReg, op1Reg, imm);
    resSpace.set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }
}
