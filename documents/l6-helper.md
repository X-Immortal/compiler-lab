# Lab6 实验指导

## 如何管理多个优化？

每个优化作为独立模块（Pass），通过统一接口交互，如使用 
`
LLVMModuleRef run(LLVMModuleRef module);
`
作为运行一次优化的接口。

## 如何构建CFG?

首先获取每个block的最后一条指令（使用 `LLVMGetBasicBlockTerminator(bb)` ），如果是一个跳转指令，则在跳转的起始基本块和目标基本块之间连接一条有向边。

## 遍历指令的同时如何删除指令?

采用延迟删除，收集需要删除的指令列表，遍历完后统一删除。或自行学习更加优雅的删除方式。


## 如何移动指令到另一个基本块?


采用如下的方法可以将 `instructionsToMove` 中的指令移动到基本块 `bb` 的末尾：

```java
LLVMBuilderRef builder = LLVMCreateBuilder();
LLVMPositionBuilderAtEnd(builder, bb);

for (LLVMValueRef inst : instructionsToMove) {
    LLVMInstructionRemoveFromParent(inst);
    LLVMInsertIntoBuilder(builder, inst);
}
```

## 需要了解的API

1. `LLVMReplaceAllUsesWith(old, new)`

   替换所有 `old` 为 `new`

   例子:

   ```java
   LLVMValueRef constInst = LLVMConstInt(LLVMTypeOf(inst), constVal, 0); // 构建一个和inst相同类型的常量
   LLVMReplaceAllUsesWith(inst, constInst); // 替换所有用到inst的地方为constInst
   ```

2. `LLVMRemoveBasicBlockFromParent(bb)`

   删除基本块 `bb`

3. `LLVMInstructionEraseFromParent(inst)`

   删除指令 `inst`

4. `LLVMConstInt(type, val, sext)`

   创建类型为 `type`, 值为 `val`, 是否符号扩展为 `sext` 的常量