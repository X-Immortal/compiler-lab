# Lab5 实验指导

## 如何遍历内存形式的 LLVM IR?

### Step1（仅对于LLVM4J用户）：

在之前的实验中，我们得到了一个 `org.llvm4j.llvm4j.Module` 类型的对象 `mod`，这个对象中存储了所有 LLVM IR。

为了方便本次实验，你需要将其转换为 `LLVMModuleRef` 对象，具体转换方式如下：

```java
var moduleRef = mod.getRef();
```

在得到 `LLVMModuleRef` 类型的对象之后，你需要按下面介绍的方式遍历内存中的LLVM IR。

### Step2：

我们已经得到了一个 `LLVMModuleRef`，这个对象中存储了所有 LLVM IR。在这次的实验中，我们需要遍历这个对象中的 IR。

可以使用如下方式遍历所有全局变量和函数。

```java
for (LLVMValueRef value = LLVMGetFirstGlobal(module); value != null; value = LLVMGetNextGlobal(value)) {
        ...
}
```

```java
for (LLVMValueRef func = LLVMGetFirstFunction(module); func != null; func = LLVMGetNextFunction(func)) {
        ...
}
```

对于一个函数（本次实验只有 main 函数，且 main 函数没有参数），我们也可以使用类似的方法遍历它的所有基本块：

```java
for (LLVMBasicBlockRef bb = LLVMGetFirstBasicBlock(func); bb != null; bb = LLVMGetNextBasicBlock(bb)) {
        ...
}
```

对于一个基本块，我们也可以使用类似的方法遍历它的所有指令：

```java
for (LLVMValueRef inst = LLVMGetFirstInstruction(bb); inst != null; inst = LLVMGetNextInstruction(inst)) {
        ...
}
```

对于一条 LLVM 指令，我们可以使用如下方式获取它的操作码、操作数数量和具体的操作数：

```java
int opcode = LLVMGetInstructionOpcode(inst);
int operandNum = LLVMGetNumOperands(inst);
if (operandNum == 2) {
    LLVMValueRef op1 = LLVMGetOperand(inst, 0);
    LLVMValueRef op2 = LLVMGetOperand(inst, 1);
}
```

## 其它你需要了解的API

1. `LLVMGetValueName(value)`

   返回 `value` 的名字

2. `LLVMGetBasicBlockName(basicBlock)`

   返回 `basicBlock` 的名字

3. `LLVMIsAGlobalVariable(value)` 

   判断 `value` 是否是全局变量

4. `LLVMGetInitializer(value)`

   返回全局变量 `value` 的初始化值

5. `LLVMIsAConstantInt(value)`

   判断 `value` 是否是int型常量

6. `LLVMConstIntGetSExtValue(value)`

   返回int型常量 `value` 的数值（符号扩展方式）

7. 更多参考：[LLVM API使用手册](./#labs/llvm-doc)

## 如何输出汇编代码？

Lab5 不同于 Lab4，需要你自己实现输出汇编代码输出到一个文件的功能。输出的方式有多种多样，比如你可以实现一个 `AsmBuilder` 来帮助你输出汇编代码：

```java
public class AsmBuilder {
    StringBuffer buffer;

    public void op2(String op, String dest, String lhs, String rhs) {
        buffer.append(String.format("  %s %s, %s, %s\n", op, dest, lhs, rhs));
    }
    
    ...
}
```

上面的代码表示 `AsmBuilder` 中的 `op2` 方法可以构建包含两个操作数的指令。
当然在这个类中你可以添加其他指令的构建方式，比如 `addi`，`lw`，`sw` 等。

## 如何写出可拓展性强的代码？

你可能会在实现 Part2 时只顾着实现完全使用内存的方法而不管 Part3。 实际上 Part2 完全使用内存也是一种寄存器分配策略（就是不分配寄存器）。
在写 Part2 时，一种比较好的方式是抽象出一个寄存器分配器（RegisterAllocator）的接口，然后实现不分配寄存器的寄存器分配策略。
那么在 Part3 时只需要实现线性扫描的寄存器分配策略，然后替换之前比较初级的寄存器分配策略即可，而不需要对原有代码做很多改动。
这就是[策略模式](https://refactoringguru.cn/design-patterns/strategy)。

一个寄存器分配器接口可能包含两个方法：`allocate` 和 `getStackSize`。分别表示给一个变量分配寄存器（或栈空间）和获取当前函数需要的栈内存大小。