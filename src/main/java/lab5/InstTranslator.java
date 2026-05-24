package lab5;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.ReservedReg;
import lab5.riscv.memory.allocator.RegAllocator;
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
    ReservedReg a0 = ReservedReg.getInstance(RegInfo.A0);
    if (LLVM.LLVMIsAConstantInt(retVal) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(retVal);
      a0.set(builder, allocator, imm);
    } else {
      Space retSpace = allocator.allocate(retVal);
      a0.set(builder, allocator, retSpace);
    }
  }

  public void handleAlloca(LLVMValueRef inst) {
    allocator.allocate(inst);
  }

  public void handleStore(LLVMValueRef inst) {
    LLVMValueRef val = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef var = LLVM.LLVMGetOperand(inst, 1);
    Space varSpace = allocator.allocate(var);
    if (LLVM.LLVMIsAConstantInt(val) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(val);
      varSpace.set(builder, allocator, imm);
    } else {
      Space valSpace = allocator.allocate(val);
      varSpace.set(builder, allocator, valSpace);
    }
  }

  public void handleLoad(LLVMValueRef inst) {
    LLVMValueRef var = LLVM.LLVMGetOperand(inst, 0);
    Space varSpace = allocator.allocate(var);
    Space valSpace = allocator.allocate(inst);
    valSpace.set(builder, allocator, varSpace);
  }

  public void handleAdd(LLVMValueRef inst) {
    LLVMValueRef op1 = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef op2 = LLVM.LLVMGetOperand(inst, 1);
    Space resSpace = allocator.allocate(inst);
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
    RegInfo op1Reg = allocator.allocate(op1).get(builder, allocator, null);
    RegInfo op2Reg = allocator.allocate(op2).get(builder, allocator, null);
    builder.buildAdd(tmpReg, op1Reg, op2Reg);
    resSpace.set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }

  private void handleAddi(LLVMValueRef op1, LLVMValueRef op2, Space resSpace) {
    int imm = (int) LLVM.LLVMConstIntGetSExtValue(op2);
    TempReg tmp = allocator.allocateTempReg();
    RegInfo tmpReg = tmp.get();
    RegInfo op1Reg = allocator.allocate(op1).get(builder, allocator, null);
    builder.buildAddi(tmpReg, op1Reg, imm);
    resSpace.set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }
}
