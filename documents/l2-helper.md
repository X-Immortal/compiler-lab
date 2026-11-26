# Lab2实验指导

由于本次实验并未要求输出语法或词法单元的名称或树形结构，因此你的`ANTLR`文件中可以做一定的修改，例如增加一个语法规则节点等，以更好地支持你完成实验内容，以下是一些修改的小建议。

### 改成左递归的形式

`ANTLR`的强大之处就在于它能够自己处理左递归和优先级关系（通过先后顺序，越靠前的优先级越高）。在`SysY语言定义`中，为了能处理左递归它采用了一种比较复杂的语法定义方式。由于`ANTLR`能自己处理左递归因此我们不需要采取它的方式，直接写成如下形式即可。所以你可以删除掉`SysY语言定义`中的关于`exp`和`cond`的语法单元（比如AddExp，PrimaryExp，UnaryExp等等），直接替换成如下形式，因为它们是语义上等价的。

``` antlr 
exp : L_PAREN exp R_PAREN
   | lVal
   | number
   | IDENT L_PAREN funcRParams? R_PAREN
   | unaryOp exp
   | exp (MUL | DIV | MOD) exp
   | exp (PLUS | MINUS) exp

cond
   : exp
   | cond (LT | GT | LE | GE) cond
   | cond (EQ | NEQ) cond
   | cond AND cond
   | cond OR cond
   ;
```

因为有些同学还是对于如何改写有疑惑，这里助教给出我们的写法。

将`SysY语言定义`的这部分：

```
Exp 		-> 	AddExp
Cond 		-> 	LorExp
Lval 		-> 	Ident {'[' Exp ']'}
PrimaryExp 	-> 	'('Exp')'|LVal|Number
Number 		-> 	IntConst
UnaryExp 	-> 	PrimaryExp | Ident '('[FuncRParams]')' | UnaryOp UnaryExp
UnaryOp 	-> 	'+' | '−' | '!'
FuncRParams	-> 	Exp { ',' Exp }
MulExp		-> 	UnaryExp | MulExp ('*' | '/' | '%') UnaryExp
AddExp		-> 	MulExp | AddExp ('+' | '−') MulExp
RelExp		-> 	AddExp | RelExp ('<' | '>' | '<=' | '>=') AddExp
EqExp		-> 	RelExp | EqExp ('==' | '!=') RelExp
LAndExp		->	EqExp | LAndExp '&&' EqExp
LOrExp		->	LAndExp | LOrExp '||' LAndExp
ConstExp	->	AddExp 
```

改写为如下形式：

```antlr 
exp
   : L_PAREN exp R_PAREN
   | lVal 
   | number
   | IDENT L_PAREN funcRParams? R_PAREN 
   | unaryOp exp 
   | exp (MUL | DIV | MOD) exp
   | exp (PLUS | MINUS) exp
   ;

cond
   : exp 
   | cond (LT | GT | LE | GE) cond
   | cond (EQ | NEQ) cond 
   | cond AND cond 
   | cond OR cond 
   ;

lVal
   : IDENT (L_BRACKT exp R_BRACKT)*
   ;

number
   : INTEGER_CONST
   ;

unaryOp
   : PLUS
   | MINUS
   | NOT
   ;

funcRParams
   : param (COMMA param)*
   ;

param
   : exp
   ;

constExp
   : exp
   ;
```

注意：改写的过程中助教为了方便大家理解实参列表`FuncRParams`以及与形参的书写形式对应，因此在`FuncRParams	-> 	Exp { ',' Exp }`的语法定义中新增了一层`FuncRParams -> Param {',' Param}`，  `Param -> Exp`，这一点在实验指导文档中也提及到了。

**注意**：以上的改写并不会改变`SysY`语言的表达能力，但这样改写后看起来就直观很多，也与大家课上学习的`ANTLR`能处理左递归相呼应。希望大家不满足于直接搬运助教的翻译结果，仔细揣摩这二者之间的等价性。

## 生成语法分析器

首先你需要根据[SysY语言定义](https://box.nju.edu.cn/f/4ac08c6cdc1b4adca00d/)中的语法规则编写SysYParser.g4（重点关注第二节“**SysY 语言的文法**”部分），并将exp与cond写成左递归的形式，然后为其生成语法分析器，请注意在这一步时要将文档中的字符串常量全部替换为已经在lab1中写过的token名。

```java
    CommonTokenStream tokens = new CommonTokenStream(sysYLexer);
    SysYParser sysYParser = new SysYParser(tokens);
```

注意，除了文档中定义的语法规则外，你也可以新增一个语法规则`program`，并对`compUnit`做出了修改，其`SysYParser.g4`文件如下：

```antlr
parser grammar SysYParser;

options {
    tokenVocab = SysYLexer;//注意使用该语句指定词法分析器；请不要修改词法分析器或语法分析器的文件名，否则Makefile可能无法正常工作，影响评测结果
}

program
   : compUnit
   ;
compUnit
   : (funcDef | decl)+ EOF
   ;
// 下面是其他的语法单元定义
```

为了让该语言的参数更直观，助教对`funcRParams`做出了修改，修改如下：

```antlr
funcRParams
   : param (COMMA param)*
   ;

param
   : exp
   ;
```

## 报告错误

语法分析器同词法分析器一样拥有ErrorListener，你可以通过类似的方式实现一个ErrorListener去完成语法错误的报告

## 遍历语法树的方式

ANTLR提供两种遍历语法树的方式，分别为Listener（监听器）和Visitor（访问者），这里仅简要介绍Visitor的使用，你可以通过打印语法树，与预期结果比对，以调试你的代码。

- Visitor的基本使用

```java
    ParseTree tree = sysYParser.program();
    SysYParserBaseVisitor visitor = new SysYParserBaseVisitor();
    visitor.visit(tree);
```

- Visitor默认将对语法树进行深度优先遍历，你可以自己实现继承自SysYParserBaseVisitor的Visitor控制对子节点的遍历顺序，可以自行定义遍历节点时以及遍历子节点前后的行为

```java
    ParseTree tree = sysYParser.program();
    //Visitor extends SysYParserBaseVisitor<Void>
    Visitor visitor = new Visitor();
    visitor.visit(tree);
```

- Visitor在访问每个节点的子节点前会调用**visitChildren**函数，本次实验中你可以通过重写这个函数来实现语法树的打印
- Visitor在访问每个终结符节点时会调用**visitTerminal**函数，打印终结符及终结符的高亮可以通过重写这个函数来实现
- 对于每一个语法规则都存在一个对应的visit函数，如exp规则对应的函数为**visitExp**，在后续实验中需要访问特定节点并做相应处理，此时需要调用这种函数
- **`sysYParser`对象是有状态的，如果你多次调用 `sysYParser.program()`，请在每次调用前使用`sysYParser.reset()`重置解析器状态**

## 根据语法规则节点获取规则名称

- 每个语法规则都有其编号，根据在.g4文件中出现的顺序确定
- 通过语法规则节点(node)的上下文(ruleContext)可以获得当前语法规则的编号
- 通过SysYParser的静态成员ruleNames可以获得所有语法规则的名称，下标与编号对应

## 提示

如果你多次提交还是没找到错误的地方，可以参考以下提示：

#### 可能的错误原因：

- 没有输出到stdout！！！
- 可能多次调用了parser.program()，后续的使用可以复用先前得到的tree（即只使用一次），或者调用parser.reset()进行缓冲区复位；
- 如果你卡在代码格式化处，可以将程序中打印空白符（空格、换行等）的部分转为打印可见字符，这样你可能会发现一些问题；
- 基准程序与题目描述存在不符，请联系助教(⊙﹏⊙)

