package lab5;

import lab5.riscv.Module;
import lab5.riscv.RISCVBuilder;
import lab5.riscv.code.BasicBlock;
import lab5.riscv.code.MainFunction;
import lab5.riscv.memory.allocator.LinearScanAllocator;
import lab5.riscv.memory.allocator.RegAllocator;
import org.bytedeco.llvm.LLVM.LLVMBasicBlockRef;
import org.bytedeco.llvm.LLVM.LLVMModuleRef;
import org.bytedeco.llvm.LLVM.LLVMValueRef;
import org.bytedeco.llvm.global.LLVM;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class RISCVGenerator {
  private final LLVMModuleRef llvmMod;
  private final Module mod = new Module();
  private final RISCVBuilder builder = new RISCVBuilder();
  private final RegAllocator allocator = new LinearScanAllocator(builder);
//  private final RegAllocator allocator = new NoneAllocator();
  private final InstTranslator translator = new InstTranslator(builder, allocator);
  private final Map<Integer, Consumer<LLVMValueRef>> instMap = new HashMap<>();

  {
    instMap.put(LLVM.LLVMRet, translator::handleRet);
    instMap.put(LLVM.LLVMAlloca, translator::handleAlloca);
    instMap.put(LLVM.LLVMStore, translator::handleStore);
    instMap.put(LLVM.LLVMLoad, translator::handleLoad);
    instMap.put(LLVM.LLVMAdd, translator::handleAdd);
    instMap.put(LLVM.LLVMSub, translator::handleSub);
    instMap.put(LLVM.LLVMMul, translator::handleMulDivRem);
    instMap.put(LLVM.LLVMSDiv, translator::handleMulDivRem);
    instMap.put(LLVM.LLVMSRem, translator::handleMulDivRem);
    instMap.put(LLVM.LLVMICmp, translator::handleIcmp);
    instMap.put(LLVM.LLVMBr, translator::handleBr);
    instMap.put(LLVM.LLVMSExt, translator::handleSext);
  }

  public RISCVGenerator(org.llvm4j.llvm4j.Module mod) {
    this.llvmMod = mod.getRef();
  }

  public void translate() {
    defineGlobalVar();
    prepare();
    visitMainFunction();
  }

  public void dump(String outputPath) {
    mod.dump(outputPath);
  }

  private void defineGlobalVar() {
    for (LLVMValueRef val = LLVM.LLVMGetFirstGlobal(llvmMod);
         val != null;
         val = LLVM.LLVMGetNextGlobal(val)) {
      String name = LLVM.LLVMGetValueName(val).getString();
      LLVMValueRef valPtr = LLVM.LLVMGetInitializer(val);
      int initVal = (int) LLVM.LLVMConstIntGetSExtValue(valPtr);
      mod.addGlobalVar(name, initVal);
      allocator.defineGlobalVar(val);
    }
  }

  private void prepare() {
    LLVMValueRef mainPtr = LLVM.LLVMGetFirstFunction(llvmMod);
    builder.positionAfter(new BasicBlock("temp"));
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(mainPtr);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
           inst != null;
           inst = LLVM.LLVMGetNextInstruction(inst)) {
        allocator.record(inst);
      }
    }

    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(mainPtr);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
           inst != null;
           inst = LLVM.LLVMGetNextInstruction(inst)) {
        if (LLVM.LLVMGetTypeKind(LLVM.LLVMTypeOf(inst)) != LLVM.LLVMVoidTypeKind) {
          allocator.allocate(inst);
        }
      }
    }

//    allocator.reset();
  }

  private void visitMainFunction() {
    LLVMValueRef mainPtr = LLVM.LLVMGetFirstFunction(llvmMod);
    int space = allocator.getStackSize();
    MainFunction main = new MainFunction(space);
    for (LLVMBasicBlockRef bb = LLVM.LLVMGetFirstBasicBlock(mainPtr);
         bb != null;
         bb = LLVM.LLVMGetNextBasicBlock(bb)) {
      BasicBlock block = visitBasicBlock(bb);
      main.addBasicBlock(block);
    }
    main.ret();
    mod.addFunction(main);
  }

  private BasicBlock visitBasicBlock(LLVMBasicBlockRef bb) {
    String label = LLVM.LLVMGetBasicBlockName(bb).getString();
    BasicBlock block = new BasicBlock(label);
    builder.positionAfter(block);
    for (LLVMValueRef inst = LLVM.LLVMGetFirstInstruction(bb);
          inst != null;
          inst = LLVM.LLVMGetNextInstruction(inst)) {
      visitInstruction(inst);
    }
    return block;
  }

  private void visitInstruction(LLVMValueRef instPtr) {
    int opcode = LLVM.LLVMGetInstructionOpcode(instPtr);
    instMap.get(opcode).accept(instPtr);
    allocator.resetTempReg();
  }
}
