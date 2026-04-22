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
  private static final Module mod = context.newModule("module");
  private static final IntegerType i32 = context.getInt32Type();
  private static final VoidType voidType = context.getVoidType();

  private final File outputFile;

  public LLVMIRGenerator(String outputPath) {
    outputFile = new File(outputPath);
  }

  @Override
  public Value visitProgram(SysYParser.ProgramContext ctx) {
    super.visitProgram(ctx);
    mod.dump(Option.of(outputFile));
    return null;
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
    visit(ctx.block());
    return super.visitFuncDef(ctx);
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
  public Value visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
    if (ctx.exp() == null) {
      throw new RuntimeException("missing return value");
    }
    Value value = visit(ctx.exp());
    builder.buildReturn(Option.of(value));
    return null;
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

  @Override
  public Value visitLValExp(SysYParser.LValExpContext ctx) {
    throw new RuntimeException("invalid expression");
  }

  @Override
  public Value visitFuncCallExp(SysYParser.FuncCallExpContext ctx) {
    throw new RuntimeException("invalid expression");
  }

  @Override
  public Value visitParensExp(SysYParser.ParensExpContext ctx) {
    Value value = visit(ctx.exp());
    if (value.isConstant()) {
      return value;
    } else {
      throw new RuntimeException("invalid value");
    }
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
      throw new RuntimeException("invalid value");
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
      throw new RuntimeException("invalid value");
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
      throw new RuntimeException("invalid value");
    }
  }

  private long not(long value) {
    return value == 0 ? 1 : 0;
  }
}
