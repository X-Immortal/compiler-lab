# compiler-lab

NJU 编译原理课程实验完整仓库（SysY 前端 + LLVM IR 生成 + RISC-V 后端 + IR 优化，`lab0`–`lab6`）。

仓库集成了 Gradle + IDEA + 参数化 JUnit 测试框架与实验文档，构建、运行和测试通过标准 Gradle 任务执行。如果你只需要不含个人实验实现的纯框架模板，见 [compiler-lab-framework](https://github.com/X-Immortal/compiler-lab-framework)。

## 实验内容与分支

- `lab0`：基础环境与文本读取（`src/main/java/lab0/`）
- `lab1`：SysY 词法分析（`SysYLexer.g4`、`src/main/java/lab1/`）
- `lab2`：SysY 语法分析与代码格式化（`SysYParser.g4`、`src/main/java/lab2/`）
- `lab3`：语义分析与类型检查（`src/main/java/lab3/`）
- `lab4`：基于 `llvm4j` 的 LLVM IR 生成（`src/main/java/lab4/`）
- `lab5`：RISC-V 汇编生成与线性扫描寄存器分配（`src/main/java/lab5/`）
- `lab6`：LLVM IR 优化 Pass——常量传播、无用变量消除、死代码消除（`src/main/java/lab6/`）
- `main`：完整实现 + 集成的 Gradle/JUnit 测试框架、参考输出生成脚本与实验讲义（`documents/`）

> 历史分支 `lab0`–`lab6` 保留课程里程碑及当时的构建脚本。以下构建说明适用于 `main`。

## 目录结构

- `src/main/antlr/SysY/`：ANTLR 4 词法与语法定义
- `src/main/java/`：各阶段实现代码与统一入口 `Main.java`
- `src/test/java/`：按目录自动发现 `.sy` 样例的参数化 JUnit 5 测试
- `src/test/test-sets/`：各阶段测试输入与参考输出（`.out` / `.ll` / `.s`）
- `src/test/tools/rars.jar`：RARS（RISC-V Assembler and Runtime Simulator），用于在 `lab5` 测试中执行生成的 `.s` 汇编并检查 `a0` 返回值与访存指令统计
- `scripts/`：参考输出生成脚本（`llvm-gen.sh`、`llvm-opt-gen.sh`、`riscv32-gen.sh`）
- `documents/`：`l0`–`l6` 实验说明与 `llvm4j.md`

## 构建与测试

构建、运行和测试独立于版本控制；需要保存代码变更时，手动执行 Git 暂存与提交。

```bash
# 编译主代码与测试
./gradlew testClasses

# 运行全量测试
./gradlew test

# 运行单个测试类 / 单个样例
./gradlew test --tests lab4.LLVMIRTest -Dcase=test1.sy

# 运行编译器
./gradlew run -PappArgs="input.sy output.ll"
```

依赖说明：`lab4` / `lab6` 部分测试需要本机具备 `lli`，`lab5` 测试直接调用仓库内置的 `src/test/tools/rars.jar`（Java 11+）。
