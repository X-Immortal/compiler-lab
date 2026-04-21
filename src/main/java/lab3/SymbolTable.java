package lab3;

import SysY.SysYParser;
import SysY.SysYParserBaseVisitor;
import lab3.scope.Scope;
import lab3.type.*;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SymbolTable {
  private Scope currentScope = new Scope(null);
  private Type currentRetType = null;
  public final SemanticErrorReporter reporter = new SemanticErrorReporter();

  private void enterScope() {
    currentScope = new Scope(currentScope);
  }

  private void exitScope() {
    currentScope = currentScope.getEnclosingScope();
  }

  public SymbolTable(ParseTree tree) {
    new SymbolTableBuilder().visit(tree);
  }

  private class SymbolTableBuilder extends SysYParserBaseVisitor<List<Type>> {
    @Override
    public List<Type> visitBType(SysYParser.BTypeContext ctx) {
      return List.of(BasicType.INT);
    }

    @Override
    public List<Type> visitConstDef(SysYParser.ConstDefContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_VAR, symbol.getLine(), symbol.getText());
        return null;
      }

      Type lhs = BasicType.INT;
      for (SysYParser.ConstExpContext expCtx : ctx.constExp()) {
        visitConstExp(expCtx);
        lhs = new ArrayType(lhs);
      }
      currentScope.define(symbol.getText(), lhs);

      Type rhs = visit(ctx.constInitVal()).get(0);
      if ((lhs instanceof ArrayType && !Objects.equals(ArrayType.defaultInstance, rhs)) ||
          (lhs instanceof BasicType && !Objects.equals(lhs, rhs))) {
        reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
      }
      return null;
    }

    @Override
    public List<Type> visitConstExpInitVal(SysYParser.ConstExpInitValContext ctx) {
      return visitConstExp(ctx.constExp());
    }

    @Override
    public List<Type> visitConstArrayInitVal(SysYParser.ConstArrayInitValContext ctx) {
      ctx.constInitVal().forEach(this::visit);
      return List.of(ArrayType.defaultInstance);
    }

    @Override
    public List<Type> visitVarDef(SysYParser.VarDefContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_VAR, symbol.getLine(), symbol.getText());
        return null;
      }

      Type lhs = BasicType.INT;
      for (SysYParser.ConstExpContext expCtx : ctx.constExp()) {
        visitConstExp(expCtx);
        lhs = new ArrayType(lhs);
      }
      currentScope.define(symbol.getText(), lhs);

      if (ctx.initVal() != null) {
        Type rhs = visit(ctx.initVal()).get(0);
        if ((lhs instanceof ArrayType && !Objects.equals(ArrayType.defaultInstance, rhs)) ||
            (lhs instanceof BasicType && !Objects.equals(lhs, rhs))) {
          reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
        }
      }
      return null;
    }

    @Override
    public List<Type> visitExpInitVal(SysYParser.ExpInitValContext ctx) {
      return visit(ctx.exp());
    }

    @Override
    public List<Type> visitArrayInitVal(SysYParser.ArrayInitValContext ctx) {
      ctx.initVal().forEach(this::visit);
      return List.of(ArrayType.defaultInstance);
    }

    @Override
    public List<Type> visitFuncDef(SysYParser.FuncDefContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_FUNC, symbol.getLine(), symbol.getText());
        return null;
      }

      currentRetType = visitFuncType(ctx.funcType()).get(0);
      List<Type> paramsType = new ArrayList<>();
      enterScope();
      if (ctx.funcFParams() != null) {
        paramsType = visitFuncFParams(ctx.funcFParams());
      }
      FunctionType type = new FunctionType(paramsType, currentRetType);
      currentScope.getEnclosingScope().define(symbol.getText(), type);
      visitBlock(ctx.block());
      exitScope();
      currentRetType = null;
      return null;
    }

    @Override
    public List<Type> visitFuncType(SysYParser.FuncTypeContext ctx) {
      if (ctx.VOID() != null) {
        return List.of(BasicType.VOID);
      } else if (ctx.INT() != null) {
        return List.of(BasicType.INT);
      } else {
        return List.of(UnknownType.instance);
      }
    }

    @Override
    public List<Type> visitFuncFParams(SysYParser.FuncFParamsContext ctx) {
      List<Type> paramsType = new ArrayList<>();
      for (SysYParser.FuncFParamContext paramCtx : ctx.funcFParam()) {
        paramsType.addAll(visitFuncFParam(paramCtx));
      }
      return paramsType;
    }

    @Override
    public List<Type> visitFuncFParam(SysYParser.FuncFParamContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_VAR, symbol.getLine(), symbol.getText());
        return List.of();
      }

      Type type = visitBType(ctx.bType()).get(0);
      if (!ctx.L_BRACKT().isEmpty()) {
        type = ArrayType.defaultInstance;
      }
      currentScope.define(symbol.getText(), type);
      return List.of(type);
    }

    @Override
    public List<Type> visitAssignmentStmt(SysYParser.AssignmentStmtContext ctx) {
      Token symbol = ctx.ASSIGN().getSymbol();
      List<Type> lhs = visitLVal(ctx.lVal());
      if (lhs.get(0) instanceof FunctionType) {
        Token lVal = ctx.lVal().IDENT().getSymbol();
        reporter.report(SemanticErrorReporter.NOT_A_L_VAL, lVal.getLine(), lVal.getText());
        return null;
      }
      List<Type> rhs = visit(ctx.exp());
      if (!Objects.equals(lhs, rhs)) {
        reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
      }
      return null;
    }

    @Override
    public List<Type> visitBlockStmt(SysYParser.BlockStmtContext ctx) {
      enterScope();
      visitBlock(ctx.block());
      exitScope();
      return null;
    }

    @Override
    public List<Type> visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
      Token symbol = ctx.RETURN().getSymbol();
      Type retType = BasicType.VOID;
      if (ctx.exp() != null) {
        retType = visit(ctx.exp()).get(0);
      }
      if (!Objects.equals(retType, currentRetType)) {
        reporter.report(SemanticErrorReporter.MISMATCHED_RET, symbol.getLine(), symbol.getText());
      }
      return null;
    }

    @Override
    public List<Type> visitNumberExp(SysYParser.NumberExpContext ctx) {
      return List.of(BasicType.INT);
    }


    @Override
    public List<Type> visitFuncCallExp(SysYParser.FuncCallExpContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      Type type = currentScope.resolve(symbol.getText());
      if (type == null) {
        reporter.report(SemanticErrorReporter.UNDEFINED_FUNC, symbol.getLine(), symbol.getText());
        if (ctx.funcRParams() != null) {
          visitFuncRParams(ctx.funcRParams());
        }
        return List.of(UnknownType.instance);
      }

      if (!(type instanceof FunctionType)) {
        reporter.report(SemanticErrorReporter.INVALID_FUNC_CALL, symbol.getLine(), symbol.getText());
        if (ctx.funcRParams() != null) {
          visitFuncRParams(ctx.funcRParams());
        }
        return List.of(UnknownType.instance);
      } else {
        FunctionType funcType = (FunctionType) type;
        List<Type> fParamsType = funcType.getParamsType();
        List<Type> rParamsType = List.of();
        if (ctx.funcRParams() != null) {
          rParamsType = visitFuncRParams(ctx.funcRParams());
        }
        if (!Objects.equals(fParamsType, rParamsType)) {
          reporter.report(SemanticErrorReporter.MISMATCHED_FUNC_PARAM, symbol.getLine(), symbol.getText());
        }
        return List.of(funcType.getRetType());
      }
    }

    @Override
    public List<Type> visitParensExp(SysYParser.ParensExpContext ctx) {
      return visit(ctx.exp());
    }

    @Override
    public List<Type> visitUnaryOpExp(SysYParser.UnaryOpExpContext ctx) {
      Token symbol = ctx.unaryOp().start;
      Type type = visit(ctx.exp()).get(0);
      if (!Objects.equals(type, BasicType.INT)) {
        reporter.report(SemanticErrorReporter.INVALID_OP, symbol.getLine(), symbol.getText());
        return List.of(UnknownType.instance);
      }
      return List.of(type);
    }

    @Override
    public List<Type> visitMulDivModExp(SysYParser.MulDivModExpContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.op, ctx.rhs);
    }

    @Override
    public List<Type> visitPlusMinusExp(SysYParser.PlusMinusExpContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.op, ctx.rhs);
    }

    @Override
    public List<Type> visitExpCond(SysYParser.ExpCondContext ctx) {
      return visit(ctx.exp());
    }

    @Override
    public List<Type> visitLessOrGreaterCond(SysYParser.LessOrGreaterCondContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.op, ctx.rhs);
    }

    @Override
    public List<Type> visitEqualCond(SysYParser.EqualCondContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.op, ctx.rhs);
    }

    @Override
    public List<Type> visitAndCond(SysYParser.AndCondContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.AND().getSymbol(), ctx.rhs);
    }

    @Override
    public List<Type> visitOrCond(SysYParser.OrCondContext ctx) {
      return visitBinaryOp(ctx.lhs, ctx.OR().getSymbol(), ctx.rhs);
    }

    private List<Type> visitBinaryOp(ParserRuleContext lhs, Token op, ParserRuleContext rhs) {
      Type type = visit(lhs).get(0);
      if (!Objects.equals(type, BasicType.INT)) {
        reporter.report(SemanticErrorReporter.INVALID_OP, op.getLine(), op.getText());
        return List.of(UnknownType.instance);
      }
      type = visit(rhs).get(0);
      if (!Objects.equals(type, BasicType.INT)) {
        reporter.report(SemanticErrorReporter.INVALID_OP, op.getLine(), op.getText());
        return List.of(UnknownType.instance);
      }
      return List.of(BasicType.INT);
    }

    @Override
    public List<Type> visitLVal(SysYParser.LValContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      Type type = currentScope.resolve(symbol.getText());
      if (type == null) {
        reporter.report(SemanticErrorReporter.UNDEFINED_VAR, symbol.getLine(), symbol.getText());
        if (!ctx.exp().isEmpty()) {
          ctx.exp().forEach(this::visit);
        }
        return List.of(UnknownType.instance);
      }

      if (type instanceof FunctionType) {
        if (!ctx.exp().isEmpty()) {
          reporter.report(SemanticErrorReporter.INVALID_BRACKT, symbol.getLine(), symbol.getText());
          type = UnknownType.instance;
        }
        ctx.exp().forEach(this::visit);
      } else {
        boolean isArr = true;
        for (SysYParser.ExpContext expCtx : ctx.exp()) {
          if (!(type instanceof ArrayType)) {
            if (isArr) {
              isArr = false;
              type = UnknownType.instance;
              reporter.report(SemanticErrorReporter.ErrorType.INVALID_BRACKT, symbol.getLine(), symbol.getText());
            }
          } else {
            type = ((ArrayType) type).getElementType();
          }
          visit(expCtx);
        }
      }

      return List.of(type);
    }

    @Override
    public List<Type> visitFuncRParams(SysYParser.FuncRParamsContext ctx) {
      List<Type> params = new ArrayList<>();
      for (SysYParser.ParamContext paramCtx : ctx.param()) {
        params.addAll(visitParam(paramCtx));
      }
      return params;
    }
  }
}
