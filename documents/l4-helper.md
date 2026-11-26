# Lab4 实验指导

## 学习 LLVM API

你可以在 [LLVM API使用手册](./#/labs/llvm-doc) 中学习如何使用 LLVM API，以及如何查找你需要的 API

### 遍历语法树生成 `LLVM IR`

仍然是新建一个 visitor 类继承 `SysYParserBaseVisitor`，并且在定义类的时候初始化父类的 `T`，我们推荐你的返回值设为`org.llvm4j.llvm4j.Value`，如下

```java
public class MyVisitor extends SysYParserBaseVisitor<Value> {
    @Override
    public Value visit(ParseTree tree) {
        ...
    }

    @Override
    public Value visitTerminal(TerminalNode node) {
        ...
    }

    @Override
    public Value visitProgram(SysYParser.ProgramContext ctx) {
        ...
    }

    @Override
    public Value visitCompUnit(SysYParser.CompUnitContext ctx) {
        ...
    }
}
```

在遍历语法树的过程中生成`LLVM IR`。

## 使用 LLVM API 生成 LLVM IR

详见[LLVM API使用手册](./#/labs/llvm-doc)

## 关于LLVM IR

LLVM IR本质上就是一种SSA（静态单赋值）形式的IR。你可以参考以下资料：

1. [Compiler Explorer](https://godbolt.org/)：支持将C语言编译成LLVM IR的在线网页（右侧选择Add new > LLVM IR即可查看）
2. [LLVM官网](https://llvm.org/)
3. 各种LLM（[ChatGPT](https://chat.openai.com/) / [DeepSeek](https://chat.deepseek.com/) / ...）

## Part2-4 可能的难点

- 需重新设计符号表，由于在 Lab3 中的符号表不能直接用于 LLVM，于是需要同学们重新设计一个符号表，符号表中保存的应该是 `Value` 类型而不是之前我们自定义的类型
    - 你需要一边访问抽象语法树生成中间代码，一边保存信息到符号表中：比如定义了一个局部变量（`int a = 1;`），你应该将这个局部变量（`Value`）保存到符号表中，等到使用时再取出来（不然就找不到这个 `a` 所对应的 `Value`了）
- 局部变量的翻译可以参考[LLVM API使用手册](./#/labs/llvm-doc)
- 请注意在构建符号表时函数参数与局部变量的相同与不同
    - 可以考虑将函数参数也作为一个特殊的局部变量去翻译
- 统一if语句与if-else语句的基本块
    - 考虑使用`if_true`、`if_false`和`next`三个基本块
- 当遇到`a > b > c`这种条件时如何翻译
    - 考虑先使用`i32`类型，等到全部计算完毕再使用`i1`
- 如何判断当前在哪一层循环中
    - 可以考虑增加一个全局的栈，每层循环压栈，这样就可以保证每次`break`或`continue`的一定是最内层循环
- 逻辑表达式的翻译
    - 课程内容进行过相关介绍，关于如何实现短路机制还请自行复习课程内容，文末附有短路回填算法的简介。

# 附：短路回填算法（Short-Circuit Backpatching）

短路回填算法是一种用于生成逻辑表达式中控制跳转的中间代码技术，广泛应用于编译器的布尔表达式处理，特别适用于 `&&`、`||` 和 `!` 的短路求值策略。

该算法的核心思想是：**延迟确定跳转目标地址**，在控制流构造完成后，通过回填（`backpatch`）的方式设置正确的跳转目标。

---

### 核心思想

每个布尔表达式维护：

- `true_list`：表达式为真时跳转的目标尚未确定的指令地址集合
- `false_list`：表达式为假时跳转的目标尚未确定的指令地址集合

通过 `backpatch(list, target)` 在适当位置设置真实跳转地址。

---

### 各类运算的回填逻辑

- **AND (`&&`)**：只有左边为真才会计算右边。将左子表达式的 `true_list` 回填至右子表达式的起始地址。
- **OR (`||`)**：只在左边为假时才会判断右边。将左子表达式的 `false_list` 回填至右子表达式的起始地址。
- **NOT (`!`)**：直接交换 `true_list` 和 `false_list`。

---

### 伪代码

```
backpatch(list, target):
    for addr in list:
        set instruction at addr to jump to target

merge(list1, list2):
    return list1 + list2
```

```
gen(expr):
    if expr is like (x < y):
        addr1 = emit("if x < y goto _")
        addr2 = emit("goto _")
        return {
            true_list: [addr1],
            false_list: [addr2],
        }

    if expr is A && B:
        a = gen(A)
        backpatch(a.true_list, B.start)
        b = gen(B)
        return {
            true_list: b.true_list,
            false_list: merge(a.false_list, b.false_list)
        }

    if expr is A || B:
        a = gen(A)
        backpatch(a.false_list, B.start)
        b = gen(B)
        return {
            true_list: merge(a.true_list, b.true_list),
            false_list: b.false_list
        }

    if expr is !A:
        a = gen(A)
        return {
            true_list: a.false_list,
            false_list: a.true_list
        }
```

- 对于 `if (E) S1 else S2`：

```
e = gen(E)
backpatch(e.true_list, S1.start)
backpatch(e.false_list, S2.start)
```

- 对于 `while (E) S`：

```
start = current_instr
e = gen(E)
backpatch(e.true_list, S.start)
backpatch(e.false_list, exit_label)
```

其中，`exit_label` 需要访问下一条语句确定。
