package lab4;

import SysY.SysYLexer;
import SysY.SysYParser;
import SysY.SysYParserBaseVisitor;
import org.antlr.v4.runtime.Token;
import org.llvm4j.llvm4j.*;
import org.llvm4j.llvm4j.Module;
import org.llvm4j.optional.Option;

import java.io.File;

public class LLVMIRGenerator extends SysYParserBaseVisitor<Value> {
  private static final Context context = new Context();
  private static final IRBuilder builder = context.newIRBuilder();
  private static final IntegerType i32 = context.getInt32Type();
  private static final VoidType voidType = context.getVoidType();
  private static final ConstantInt zero = i32.getConstant(0, false);

  private final Module mod = context.newModule("module");
  private final File outputFile;
  private Function currentFunction = null;

  private Scope currentScope = null;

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
      currentScope.define(name, globalVar);
    } else {
      AllocaInstruction alloca = builder.buildAlloca(i32, Option.empty());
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
      AllocaInstruction alloca = builder.buildAlloca(i32, Option.empty());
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
    Type type = visitFuncType(ctx.funcType()).getType();
    if (!type.isIntegerType()) {
      throw new RuntimeException("invalid return type of main");
    }
    if (!ctx.IDENT().getText().equals("main")) {
      throw new RuntimeException("invalid function: " + ctx.IDENT().getText());
    }
    if (ctx.funcFParams() != null) {
      throw new RuntimeException("invalid function: " + ctx.IDENT().getText());
    }
    if (ctx.block().getChildCount() != 3 ||
        !(ctx.block().getChild(1) instanceof SysYParser.ReturnStmtContext)) {
      throw new RuntimeException("invalid function: " + ctx.IDENT().getText());
    }
    Function main = mod.addFunction("main",
        context.getFunctionType(type, new Type[0], false));
    BasicBlock entryBlock = context.newBasicBlock(main.getName() + "Entry");
    main.addBasicBlock(entryBlock);
    builder.positionAfter(entryBlock);
    currentFunction = main;
    enterScope();
    visit(ctx.block());
    exitScope();
    currentFunction = null;
    return null;
  }

  @Override
  public Value visitFuncType(SysYParser.FuncTypeContext ctx) {
    switch (ctx.getStart().getType()) {
      case SysYLexer.INT:
        return i32.getConstantNull();
      case SysYLexer.VOID:
        return voidType.getConstantUndef();
      default:
        throw new RuntimeException("invalid function return type: " + ctx.getText());
    }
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
  public Value visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
    if (ctx.exp() == null) {
      throw new RuntimeException("missing return value");
    }
    Value value = visit(ctx.exp());
    builder.buildReturn(Option.of(value));
    return null;
  }

  @Override
  public Value visitLValExp(SysYParser.LValExpContext ctx) {
    Value ptr = visitLVal(ctx.lVal());
    LoadInstruction load = builder.buildLoad(ptr, Option.empty());
    return load.getLValue();
  }

  @Override
  public Value visitFuncCallExp(SysYParser.FuncCallExpContext ctx) {
    throw new RuntimeException("invalid expression");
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
          return builder.buildIntSub(zero, value, WrapSemantics.Unspecified, Option.empty());
        case SysYLexer.NOT:
          Value tmp = builder.buildIntCompare(IntPredicate.Equal, value, zero, Option.empty());
          return builder.buildSignExt(tmp, i32, Option.empty());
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
          return builder.buildIntMul(lhs, rhs, WrapSemantics.Unspecified, Option.empty());
        case SysYLexer.DIV:
          return builder.buildSignedDiv(lhs, rhs, false, Option.empty());
        case SysYLexer.MOD:
          return builder.buildSignedRem(lhs, rhs, Option.empty());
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
          return builder.buildIntAdd(lhs, rhs, WrapSemantics.Unspecified, Option.empty());
        case SysYLexer.MINUS:
          return builder.buildIntSub(lhs, rhs, WrapSemantics.Unspecified, Option.empty());
        default:
          throw new RuntimeException("invalid value");
      }
    }
  }

  private long not(long value) {
    return value == 0 ? 1 : 0;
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
        return i32.getConstant(Integer.parseInt(number.getText(), 10), false);
      case SysYLexer.OCTONARY_CONST:
        return i32.getConstant(Integer.parseInt(number.getText(), 8), false);
      case SysYLexer.HEX_CONST:
        return i32.getConstant(Integer.parseInt(number.getText(), 16), false);
      default:
        throw new RuntimeException("invalid const number: " + number.getText());
    }
  }
}
