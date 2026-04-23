package lab4;

import SysY.SysYLexer;
import SysY.SysYParser;
import SysY.SysYParserBaseVisitor;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.llvm4j.llvm4j.*;
import org.llvm4j.llvm4j.Module;
import org.llvm4j.optional.Option;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class LLVMIRGenerator extends SysYParserBaseVisitor<Value> {
  private static final Context context = new Context();
  private static final IRBuilder builder = context.newIRBuilder();
  private static final IntegerType i32 = context.getInt32Type();
  private static final VoidType voidType = context.getVoidType();
  private static final ConstantInt zero = i32.getConstantNull();

  private final Module mod = context.newModule("module");
  private final File outputFile;
  private final Deque<BasicBlock> breakLabels = new ArrayDeque<>();
  private final Deque<BasicBlock> continueLabels = new ArrayDeque<>();

  private Function currentFunction = null;
  private Scope currentScope = null;
  private BasicBlock labelTrue = null;
  private BasicBlock labelFalse = null;
  private BasicBlock labelNext = null;
  private boolean genBranch = false;
  private BasicBlock retBlock = null;
  private Value retVal = null;
  private boolean blockEnded = false;

  private void enterScope() {
    currentScope = new Scope(currentScope);
  }

  private void exitScope() {
    currentScope = currentScope.getEnclosingScope();
  }

  public LLVMIRGenerator(String outputPath) {
    outputFile = new File(outputPath);
  }

  @Override
  public Value visitProgram(SysYParser.ProgramContext ctx) {
    enterScope();
    super.visitProgram(ctx);
    exitScope();
    mod.dump(Option.of(outputFile));
    return null;
  }

  public Type getBType(SysYParser.BTypeContext ctx) {
    switch (ctx.start.getType()) {
      case SysYLexer.INT:
        return i32;
      default:
        throw new RuntimeException("invalid type: " + ctx.start.getText());
    }
  }

  @Override
  public Value visitConstDef(SysYParser.ConstDefContext ctx) {
    if (!ctx.constExp().isEmpty()) {
      throw new RuntimeException("should not have array");
    }

    String name = ctx.IDENT().getText();
    Value value = visit(ctx.constInitVal());
    if (currentScope.isGlobalScope()) {
      if (!value.isConstant()) {
        throw new RuntimeException("const init value must be constant expression");
      }
      GlobalVariable globalVar = mod.addGlobalVariable(name, i32, Option.empty()).unwrap();
      globalVar.setInitializer((ConstantInt) value);
      globalVar.setImmutable(true);
      currentScope.define(name, globalVar);
    } else {
      AllocaInstruction alloca = builder.buildAlloca(i32, Option.of(name));
      Value ptr = alloca.getLValue();
      builder.buildStore(ptr, value);
      currentScope.define(name, ptr);
    }
    return null;
  }

  @Override
  public Value visitConstArrayInitVal(SysYParser.ConstArrayInitValContext ctx) {
    throw new RuntimeException("should not have array");
  }

  @Override
  public Value visitVarDef(SysYParser.VarDefContext ctx) {
    if (!ctx.constExp().isEmpty()) {
      throw new RuntimeException("should not have array");
    }

    String name = ctx.IDENT().getText();
    if (currentScope.isGlobalScope()) {
      GlobalVariable globalVar = mod.addGlobalVariable(name, i32, Option.empty()).unwrap();
      currentScope.define(name, globalVar);

      if (ctx.initVal() != null) {
        Value value = visit(ctx.initVal());
        if (!value.isConstant()) {
          throw new RuntimeException("const init value must be constant expression");
        }
        globalVar.setInitializer((ConstantInt) value);
      } else {
        globalVar.setInitializer(zero);
      }
    } else {
      AllocaInstruction alloca = builder.buildAlloca(i32, Option.of(name));
      Value ptr = alloca.getLValue();
      currentScope.define(name, ptr);

      if (ctx.initVal() != null) {
        Value value = visit(ctx.initVal());
        builder.buildStore(ptr, value);
      }
    }
    return null;
  }

  @Override
  public Value visitArrayInitVal(SysYParser.ArrayInitValContext ctx) {
    throw new RuntimeException("should not have array");
  }

  @Override
  public Value visitFuncDef(SysYParser.FuncDefContext ctx) {
    Type type = getFuncType(ctx.funcType());
    String name = ctx.IDENT().getText();

    Type[] paramsType = new Type[0];
    if (ctx.funcFParams() != null) {
      paramsType = getFuncFParamsType(ctx.funcFParams());
    }

    Function func = mod.addFunction(name,
        context.getFunctionType(type, paramsType, false));
    currentScope.define(name, func);

    retBlock = context.newBasicBlock("ret");

    BasicBlock entryBlock = context.newBasicBlock(func.getName() + "Entry");
    func.addBasicBlock(entryBlock);
    builder.positionAfter(entryBlock);
    blockEnded = false;

    if (!type.isVoidType()) {
      AllocaInstruction alloca = builder.buildAlloca(type, Option.of("retval"));
      retVal = alloca.getLValue();
      builder.buildStore(retVal, zero);
    }

    currentFunction = func;
    enterScope();

    if (ctx.funcFParams() != null) {
      visitFuncFParams(ctx.funcFParams());
    }

    visit(ctx.block());

    if (!blockEnded) {
      builder.buildBranch(retBlock);
    }

    func.addBasicBlock(retBlock);
    builder.positionAfter(retBlock);
    if (type.isVoidType()) {
      builder.buildReturn(Option.empty());
    } else {
      LoadInstruction load = builder.buildLoad(retVal, Option.of("retval"));
      builder.buildReturn(Option.of(load.getLValue()));
    }

    exitScope();
    currentFunction = null;
    retBlock = null;
    return null;
  }

  public Type getFuncType(SysYParser.FuncTypeContext ctx) {
    switch (ctx.getStart().getType()) {
      case SysYLexer.INT:
        return i32;
      case SysYLexer.VOID:
        return voidType;
      default:
        throw new RuntimeException("invalid function return type: " + ctx.getText());
    }
  }

  @Override
  public Value visitFuncFParams(SysYParser.FuncFParamsContext ctx) {
    List<SysYParser.FuncFParamContext> params = ctx.funcFParam();
    for (int i = 0; i < params.size(); ++i) {
      String name = params.get(i).IDENT().getText();
      Argument param = currentFunction.getParameter(i).unwrap();
      param.setName(name);
      AllocaInstruction alloca = builder.buildAlloca(param.getType(), Option.of(name));
      currentScope.define(name, alloca.getLValue());
    }
    for (int i = 0; i < params.size(); ++i) {
      String name = params.get(i).IDENT().getText();
      Argument param = currentFunction.getParameter(i).unwrap();
      Value ptr = currentScope.resolve(name);
      builder.buildStore(ptr, param);
    }
    return null;
  }

  public Type[] getFuncFParamsType(SysYParser.FuncFParamsContext ctx) {
    Type[] params = new Type[ctx.funcFParam().size()];
    for (int i = 0; i < ctx.funcFParam().size(); ++i) {
      params[i] = getFuncFParamType(ctx.funcFParam(i));
    }
    return params;
  }

  public Type getFuncFParamType(SysYParser.FuncFParamContext ctx) {
    if (!ctx.L_BRACKT().isEmpty()) {
      throw new RuntimeException("should not have array");
    }
    return getBType(ctx.bType());
  }

  @Override
  public Value visitBlock(SysYParser.BlockContext ctx) {
    for (int i = 1; i < ctx.children.size() - 1; i++) {
      ParseTree child = ctx.getChild(i);
      if (child instanceof SysYParser.IfStmtContext ||
          child instanceof SysYParser.IfElseStmtContext ||
          child instanceof SysYParser.WhileStmtContext) {
        BasicBlock next = labelNext;
        labelNext = context.newBasicBlock("next");
        visit(child);
        currentFunction.addBasicBlock(labelNext);
        builder.positionAfter(labelNext);
        blockEnded = false;
        labelNext = next;
      } else {
        visit(child);
      }
    }
    return null;
  }

  @Override
  public Value visitAssignmentStmt(SysYParser.AssignmentStmtContext ctx) {
    Value lhs = visitLVal(ctx.lVal());
    Value rhs = visit(ctx.exp());
    builder.buildStore(lhs, rhs);
    return null;
  }

  @Override
  public Value visitBlockStmt(SysYParser.BlockStmtContext ctx) {
    enterScope();
    visitBlock(ctx.block());
    exitScope();
    return null;
  }

  @Override
  public Value visitIfElseStmt(SysYParser.IfElseStmtContext ctx) {
    boolean gen = genBranch;
    BasicBlock parentTrue = labelTrue;
    BasicBlock parentFalse = labelFalse;
    genBranch = true;
    labelTrue = context.newBasicBlock("if.true");
    labelFalse = context.newBasicBlock("if.false");
    visit(ctx.cond());

    currentFunction.addBasicBlock(labelTrue);
    builder.positionAfter(labelTrue);
    blockEnded = false;
    visit(ctx.ifStmt);
    if (!blockEnded) {
      builder.buildBranch(labelNext);
      blockEnded = true;
    }

    currentFunction.addBasicBlock(labelFalse);
    builder.positionAfter(labelFalse);
    blockEnded = false;
    visit(ctx.elseStmt);
    if (!blockEnded) {
      builder.buildBranch(labelNext);
      blockEnded = true;
    }

    genBranch = gen;
    labelTrue = parentTrue;
    labelFalse = parentFalse;
    return null;
  }

  @Override
  public Value visitIfStmt(SysYParser.IfStmtContext ctx) {
    boolean gen = genBranch;
    BasicBlock parentTrue = labelTrue;
    BasicBlock parentFalse = labelFalse;
    genBranch = true;
    labelTrue = context.newBasicBlock("if.true");
    labelFalse = labelNext;
    visit(ctx.cond());

    currentFunction.addBasicBlock(labelTrue);
    builder.positionAfter(labelTrue);
    blockEnded = false;
    visit(ctx.stmt());
    if (!blockEnded) {
      builder.buildBranch(labelNext);
      blockEnded = true;
    }

    genBranch = gen;
    labelTrue = parentTrue;
    labelFalse = parentFalse;
    return null;
  }

  @Override
  public Value visitWhileStmt(SysYParser.WhileStmtContext ctx) {
    BasicBlock begin = context.newBasicBlock("begin");
    builder.buildBranch(begin);
    currentFunction.addBasicBlock(begin);
    builder.positionAfter(begin);
    blockEnded = false;

    boolean gen = genBranch;
    BasicBlock parentTrue = labelTrue;
    BasicBlock parentFalse = labelFalse;
    genBranch = true;
    labelTrue = context.newBasicBlock("while.true");
    labelFalse = labelNext;
    visit(ctx.cond());

    currentFunction.addBasicBlock(labelTrue);
    builder.positionAfter(labelTrue);
    blockEnded = false;
    BasicBlock next = labelNext;
    labelNext = begin;
    continueLabels.push(begin);
    breakLabels.push(labelFalse);
    visit(ctx.stmt());
    continueLabels.pop();
    breakLabels.pop();
    if (!blockEnded) {
      builder.buildBranch(labelNext);
      blockEnded = true;
    }

    genBranch = gen;
    labelTrue = parentTrue;
    labelFalse = parentFalse;
    labelNext = next;
    return null;
  }

  @Override
  public Value visitBreakStmt(SysYParser.BreakStmtContext ctx) {
    if (breakLabels.isEmpty()) {
      throw new RuntimeException("invalid break statement");
    }
    builder.buildBranch(breakLabels.peek());
    blockEnded = true;
    return null;
  }

  @Override
  public Value visitContinueStmt(SysYParser.ContinueStmtContext ctx) {
    if (continueLabels.isEmpty()) {
      throw new RuntimeException("invalid continue statement");
    }
    builder.buildBranch(continueLabels.peek());
    blockEnded = true;
    return null;
  }

  @Override
  public Value visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
    if (ctx.exp() != null) {
      builder.buildStore(retVal, visit(ctx.exp()));
    }
    builder.buildBranch(retBlock);
    blockEnded = true;
    return null;
  }

  @Override
  public Value visitLValExp(SysYParser.LValExpContext ctx) {
    Value ptr = visitLVal(ctx.lVal());
    LoadInstruction load;
    if (ptr instanceof GlobalVariable) {
      load = builder.buildLoad(ptr, Option.empty());
    } else {
      load = builder.buildLoad(ptr, Option.of(ctx.lVal().IDENT().getText()));
    }
    return load.getLValue();
  }

  @Override
  public Value visitFuncCallExp(SysYParser.FuncCallExpContext ctx) {
    Function func = (Function) currentScope.resolve(ctx.IDENT().getText());
    Value[] args = new Value[0];
    if (ctx.funcRParams() != null) {
      args = getFuncRParamsValue(ctx.funcRParams());
    }
    return builder.buildCall(func, args, Option.empty());
  }

  @Override
  public Value visitParensExp(SysYParser.ParensExpContext ctx) {
    return visit(ctx.exp());
  }

  @Override
  public Value visitUnaryOpExp(SysYParser.UnaryOpExpContext ctx) {
    Value value = visit(ctx.exp());
    if (value.isConstant()) {
      long val = ((ConstantInt) value).getSignExtendedValue();
      switch (ctx.unaryOp().start.getType()) {
        case SysYLexer.PLUS:
          return value;
        case SysYLexer.MINUS:
          return i32.getConstant(-val, false);
        case SysYLexer.NOT:
          return i32.getConstant(not(val), false);
        default:
          throw new RuntimeException("invalid value");
      }
    } else {
      switch (ctx.unaryOp().start.getType()) {
        case SysYLexer.PLUS:
          return value;
        case SysYLexer.MINUS:
          return builder.buildIntSub(zero, value, WrapSemantics.Unspecified, Option.of("sub"));
        case SysYLexer.NOT:
          Value tmp = builder.buildIntCompare(IntPredicate.Equal, value, zero, Option.of("not"));
          return builder.buildSignExt(tmp, i32, Option.of("sext"));
        default:
          throw new RuntimeException("invalid value");
      }
    }
  }

  @Override
  public Value visitMulDivModExp(SysYParser.MulDivModExpContext ctx) {
    Value lhs = visit(ctx.lhs);
    Value rhs = visit(ctx.rhs);
    if (lhs.isConstant() && rhs.isConstant()) {
      long lVal = ((ConstantInt) lhs).getSignExtendedValue();
      long rVal = ((ConstantInt) rhs).getSignExtendedValue();
      switch (ctx.op.getType()) {
        case SysYLexer.MUL:
          return i32.getConstant(lVal * rVal, false);
        case SysYLexer.DIV:
          return i32.getConstant(lVal / rVal, false);
        case SysYLexer.MOD:
          return i32.getConstant(lVal % rVal, false);
        default:
          throw new RuntimeException("invalid value");
      }
    } else {
      switch (ctx.op.getType()) {
        case SysYLexer.MUL:
          return builder.buildIntMul(lhs, rhs, WrapSemantics.Unspecified, Option.of("mul"));
        case SysYLexer.DIV:
          return builder.buildSignedDiv(lhs, rhs, false, Option.of("div"));
        case SysYLexer.MOD:
          return builder.buildSignedRem(lhs, rhs, Option.of("mod"));
        default:
          throw new RuntimeException("invalid value");
      }
    }
  }

  @Override
  public Value visitPlusMinusExp(SysYParser.PlusMinusExpContext ctx) {
    Value lhs = visit(ctx.lhs);
    Value rhs = visit(ctx.rhs);
    if (lhs.isConstant() && rhs.isConstant()) {
      long lVal = ((ConstantInt) lhs).getSignExtendedValue();
      long rVal = ((ConstantInt) rhs).getSignExtendedValue();
      switch (ctx.op.getType()) {
        case SysYLexer.PLUS:
          return i32.getConstant(lVal + rVal, false);
        case SysYLexer.MINUS:
          return i32.getConstant(lVal - rVal, false);
        default:
          throw new RuntimeException("invalid value");
      }
    } else {
      switch (ctx.op.getType()) {
        case SysYLexer.PLUS:
          return builder.buildIntAdd(lhs, rhs, WrapSemantics.Unspecified, Option.of("add"));
        case SysYLexer.MINUS:
          return builder.buildIntSub(lhs, rhs, WrapSemantics.Unspecified, Option.of("sub"));
        default:
          throw new RuntimeException("invalid value");
      }
    }
  }

  private long not(long value) {
    return value == 0 ? 1 : 0;
  }

  @Override
  public Value visitExpCond(SysYParser.ExpCondContext ctx) {
    if (genBranch) {
      Value value = visit(ctx.exp());
      Value cond = builder.buildIntCompare(IntPredicate.NotEqual, value, zero, Option.of("cond"));
      builder.buildConditionalBranch(cond, labelTrue, labelFalse);
      return null;
    } else {
      return visit(ctx.exp());
    }
  }

  @Override
  public Value visitLessOrGreaterCond(SysYParser.LessOrGreaterCondContext ctx) {
    boolean gen = genBranch;
    genBranch = false;
    Value lhs = visit(ctx.lhs);
    Value rhs = visit(ctx.rhs);
    genBranch = gen;

    Value cond;
    switch (ctx.op.getType()) {
      case SysYLexer.LT:
        cond = builder.buildIntCompare(IntPredicate.SignedLessThan, lhs, rhs, Option.of("cond"));
        break;
      case SysYLexer.GT:
        cond = builder.buildIntCompare(IntPredicate.SignedGreaterThan, lhs, rhs, Option.of("cond"));
        break;
      case SysYLexer.LE:
        cond = builder.buildIntCompare(IntPredicate.SignedLessEqual, lhs, rhs, Option.of("cond"));
        break;
      case SysYLexer.GE:
        cond = builder.buildIntCompare(IntPredicate.SignedGreaterEqual, lhs, rhs, Option.of("cond"));
        break;
      default:
        throw new RuntimeException("invalid condition");
    }

    if (genBranch) {
      builder.buildConditionalBranch(cond, labelTrue, labelFalse);
      return null;
    } else {
      return builder.buildSignExt(cond, i32, Option.of("sext"));
    }
  }

  @Override
  public Value visitEqualCond(SysYParser.EqualCondContext ctx) {
    boolean gen = genBranch;
    genBranch = false;
    Value lhs = visit(ctx.lhs);
    Value rhs = visit(ctx.rhs);
    genBranch = gen;

    Value cond;
    switch (ctx.op.getType()) {
      case SysYLexer.EQ:
        cond = builder.buildIntCompare(IntPredicate.Equal, lhs, rhs, Option.of("cond"));
        break;
      case SysYLexer.NEQ:
        cond = builder.buildIntCompare(IntPredicate.NotEqual, lhs, rhs, Option.of("cond"));
        break;
      default:
        throw new RuntimeException("invalid condition");
    }

    if (genBranch) {
      builder.buildConditionalBranch(cond, labelTrue, labelFalse);
      return null;
    } else {
      return builder.buildSignExt(cond, i32, Option.of("sext"));
    }
  }

  @Override
  public Value visitAndCond(SysYParser.AndCondContext ctx) {
    if (!genBranch) {
      throw new RuntimeException("should generate branch here");
    }

    BasicBlock lhsTrue = context.newBasicBlock("clhs.true");

    BasicBlock parentTrue = labelTrue;
    labelTrue = lhsTrue;
    visit(ctx.lhs);
    labelTrue = parentTrue;

    currentFunction.addBasicBlock(lhsTrue);
    builder.positionAfter(lhsTrue);
    blockEnded = false;
    visit(ctx.rhs);

    return null;
  }

  @Override
  public Value visitOrCond(SysYParser.OrCondContext ctx) {
    if (!genBranch) {
      throw new RuntimeException("should generate branch here");
    }

    BasicBlock lhsFalse = context.newBasicBlock("clhs.false");

    BasicBlock parentFalse = labelFalse;
    labelFalse = lhsFalse;
    visit(ctx.lhs);
    labelFalse = parentFalse;

    currentFunction.addBasicBlock(lhsFalse);
    builder.positionAfter(lhsFalse);
    blockEnded = false;
    visit(ctx.rhs);

    return null;
  }

  @Override
  public Value visitLVal(SysYParser.LValContext ctx) {
    if (!ctx.exp().isEmpty()) {
      throw new RuntimeException("should not have array");
    }
    return currentScope.resolve(ctx.IDENT().getText());
  }

  @Override
  public Value visitNumber(SysYParser.NumberContext ctx) {
    Token number = ctx.start;
    switch (number.getType()) {
      case SysYLexer.DECIMAL_CONST:
        return i32.getConstant(Long.parseLong(number.getText(), 10), false);
      case SysYLexer.OCTONARY_CONST:
        return i32.getConstant(Long.parseLong(number.getText(), 8), false);
      case SysYLexer.HEX_CONST:
        return i32.getConstant(Long.parseLong(number.getText().substring(2), 16), false);
      default:
        throw new RuntimeException("invalid const number: " + number.getText());
    }
  }

  public Value[] getFuncRParamsValue(SysYParser.FuncRParamsContext ctx) {
    List<SysYParser.ParamContext> params = ctx.param();
    Value[] args = new Value[params.size()];
    for (int i = 0; i < params.size(); ++i) {
      args[i] = visit(params.get(i));
    }
    return args;
  }
}
