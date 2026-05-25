package lab5;

import lab5.riscv.RISCVBuilder;
import lab5.riscv.memory.RegInfo;
import lab5.riscv.memory.ReservedReg;
import lab5.riscv.memory.Space;
import lab5.riscv.memory.TempReg;
import lab5.riscv.memory.allocator.RegAllocator;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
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
    LLVMValueRef op1Ptr = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef op2Ptr = LLVM.LLVMGetOperand(inst, 1);
    if (LLVM.LLVMIsAConstantInt(op1Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op1Ptr);
      Space op2 = allocator.allocate(op2Ptr);
      handleAddi(op2, imm, inst);
    } else if (LLVM.LLVMIsAConstantInt(op2Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op2Ptr);
      Space op1 = allocator.allocate(op1Ptr);
      handleAddi(op1, imm, inst);
    } else {
      Space op1 = allocator.allocate(op1Ptr);
      Space op2 = allocator.allocate(op2Ptr);
      handleArithOpWithoutImm(op1, op2, inst);
    }
  }

  private void handleArithOpWithoutImm(Space op1, Space op2, LLVMValueRef inst) {
    Space resSpace = allocator.allocate(inst);
    TempReg resTmp = allocator.allocateTempReg();
    RegInfo resReg = resTmp.get();
    RegInfo op1Reg = op1.get(builder, allocator, null);
    RegInfo op2Reg = op2.get(builder, allocator, null);

    int opcode = LLVM.LLVMGetInstructionOpcode(inst);
    switch (opcode) {
      case LLVM.LLVMAdd:
        builder.buildAdd(resReg, op1Reg, op2Reg);
        break;
      case LLVM.LLVMSub:
        builder.buildSub(resReg, op1Reg, op2Reg);
        break;
      case LLVM.LLVMMul:
        builder.buildMul(resReg, op1Reg, op2Reg);
        break;
      case LLVM.LLVMSDiv:
        builder.buildDiv(resReg, op1Reg, op2Reg);
        break;
      case LLVM.LLVMSRem:
        builder.buildRem(resReg, op1Reg, op2Reg);
        break;
      default:
        throw new RuntimeException("invalid operator");
    }

    resSpace.set(builder, allocator, resTmp);
    allocator.releaseTempReg(resTmp);
  }

  private void handleAddi(Space varOp, int imm, LLVMValueRef inst) {
    Space resSpace = allocator.allocate(inst);
    TempReg tmp = allocator.allocateTempReg();
    RegInfo tmpReg = tmp.get();
    RegInfo op1Reg = varOp.get(builder, allocator, null);
    builder.buildAddi(tmpReg, op1Reg, imm);
    resSpace.set(builder, allocator, tmp);
    allocator.releaseTempReg(tmp);
  }

  public void handleSub(LLVMValueRef inst) {
    LLVMValueRef op1Ptr = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef op2Ptr = LLVM.LLVMGetOperand(inst, 1);
    if (LLVM.LLVMIsAConstantInt(op1Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op1Ptr);
      TempReg immTmp = allocator.allocateTempReg();
      immTmp.set(builder, allocator, imm);
      Space op2 = allocator.allocate(op2Ptr);
      handleArithOpWithoutImm(immTmp, op2, inst);
      allocator.releaseTempReg(immTmp);
    } else if (LLVM.LLVMIsAConstantInt(op2Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op2Ptr);
      Space op1 = allocator.allocate(op1Ptr);
      handleAddi(op1, -imm, inst);
    } else {
      Space op1 = allocator.allocate(op1Ptr);
      Space op2 = allocator.allocate(op2Ptr);
      handleArithOpWithoutImm(op1, op2, inst);
    }
  }

  public void handleMulDivRem(LLVMValueRef inst) {
    LLVMValueRef op1Ptr = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef op2Ptr = LLVM.LLVMGetOperand(inst, 1);
    if (LLVM.LLVMIsAConstantInt(op1Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op1Ptr);
      TempReg immTmp = allocator.allocateTempReg();
      immTmp.set(builder, allocator, imm);
      Space op2 = allocator.allocate(op2Ptr);
      handleArithOpWithoutImm(immTmp, op2, inst);
      allocator.releaseTempReg(immTmp);
    } else if (LLVM.LLVMIsAConstantInt(op2Ptr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(op2Ptr);
      TempReg immTmp = allocator.allocateTempReg();
      immTmp.set(builder, allocator, imm);
      Space op1 = allocator.allocate(op1Ptr);
      handleArithOpWithoutImm(op1, immTmp, inst);
      allocator.releaseTempReg(immTmp);
    } else {
      Space op1 = allocator.allocate(op1Ptr);
      Space op2 = allocator.allocate(op2Ptr);
      handleArithOpWithoutImm(op1, op2, inst);
    }
  }

  public void handleIcmp(LLVMValueRef inst) {
    int pred = LLVM.LLVMGetICmpPredicate(inst);
    LLVMValueRef lhsPtr = LLVM.LLVMGetOperand(inst, 0);
    LLVMValueRef rhsPtr = LLVM.LLVMGetOperand(inst, 1);
    Space res = allocator.allocate(inst);

    RegInfo lhsReg, rhsReg;
    if (LLVM.LLVMIsAConstantInt(lhsPtr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(lhsPtr);
      TempReg lhsTmp = allocator.allocateTempReg();
      lhsTmp.set(builder, allocator, imm);
      lhsReg = lhsTmp.get();
      rhsReg = allocator.allocate(rhsPtr).get(builder, allocator, null);
    } else if (LLVM.LLVMIsAConstantInt(rhsPtr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(rhsPtr);
      TempReg rhsTmp = allocator.allocateTempReg();
      rhsTmp.set(builder, allocator, imm);
      rhsReg = rhsTmp.get();
      lhsReg = allocator.allocate(lhsPtr).get(builder, allocator, null);
    } else {
      lhsReg = allocator.allocate(lhsPtr).get(builder, allocator, null);
      rhsReg = allocator.allocate(rhsPtr).get(builder, allocator, null);
    }

    TempReg tmp = allocator.allocateTempReg();
    RegInfo tmpReg = tmp.get();
    switch (pred) {
      case LLVM.LLVMIntEQ:
        builder.buildSub(tmpReg, lhsReg, rhsReg);
        builder.buildSeqz(tmpReg, tmpReg);
        break;
      case LLVM.LLVMIntNE:
        builder.buildSub(tmpReg, lhsReg, rhsReg);
        builder.buildSnez(tmpReg, tmpReg);
        break;
      case LLVM.LLVMIntSLT:
        builder.buildSlt(tmpReg, lhsReg, rhsReg);
        break;
      case LLVM.LLVMIntSLE:
        builder.buildSlt(tmpReg, rhsReg, lhsReg);
        builder.buildSeqz(tmpReg, tmpReg);
        break;
      case LLVM.LLVMIntSGT:
        builder.buildSlt(tmpReg, rhsReg, lhsReg);
        break;
      case LLVM.LLVMIntSGE:
        builder.buildSlt(tmpReg, lhsReg, rhsReg);
        builder.buildSeqz(tmpReg, tmpReg);
        break;
      default:
        throw new RuntimeException("invalid compare predication");
    }
    res.set(builder, allocator, tmp);
  }

  public void handleBr(LLVMValueRef inst) {
    if (LLVM.LLVMGetNumOperands(inst) == 1) {
      LLVMBasicBlockRef labelPtr = LLVM.LLVMGetSuccessor(inst, 0);
      String label = LLVM.LLVMGetBasicBlockName(labelPtr).getString();
      builder.buildJ(label);
    } else {
      LLVMValueRef condPtr = LLVM.LLVMGetOperand(inst, 0);
//      LLVMBasicBlockRef truePtr = LLVM.LLVMValueAsBasicBlock(LLVM.LLVMGetOperand(inst, 2));
//      LLVMBasicBlockRef falsePtr = LLVM.LLVMValueAsBasicBlock(LLVM.LLVMGetOperand(inst, 1));
      LLVMBasicBlockRef truePtr = LLVM.LLVMGetSuccessor(inst, 0);
      LLVMBasicBlockRef falsePtr = LLVM.LLVMGetSuccessor(inst, 1);
      String trueLabel = LLVM.LLVMGetBasicBlockName(truePtr).getString();
      String falseLabel = LLVM.LLVMGetBasicBlockName(falsePtr).getString();
      if (LLVM.LLVMIsAConstantInt(condPtr) != null) {
        long cond = LLVM.LLVMConstIntGetSExtValue(condPtr);
        if (cond != 0) {
          builder.buildJ(trueLabel);
        } else {
          builder.buildJ(falseLabel);
        }
      } else {
        Space cond = allocator.allocate(condPtr);
        RegInfo condReg = cond.get(builder, allocator, null);
        builder.buildBnez(condReg, trueLabel);
        builder.buildJ(falseLabel);
      }
    }
  }

  public void handleSext(LLVMValueRef inst) {
    LLVMValueRef opPtr = LLVM.LLVMGetOperand(inst, 0);
    Space res = allocator.allocate(inst);
    if (LLVM.LLVMIsAConstantInt(opPtr) != null) {
      int imm = (int) LLVM.LLVMConstIntGetSExtValue(opPtr);
      res.set(builder, allocator, imm);
    } else {
      Space op = allocator.allocate(opPtr);
      res.set(builder, allocator, op);
    }
  }
}
