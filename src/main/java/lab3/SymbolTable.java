package lab3;

import SysY.SysYParser;
import SysY.SysYParserBaseVisitor;
import lab3.scope.Scope;
import lab3.type.*;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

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
    public List<Type> visitBlockStmt(SysYParser.BlockStmtContext ctx) {
      enterScope();
      visitBlock(ctx.block());
      exitScope();
      return null;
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
    public List<Type> visitFuncCallExp(SysYParser.FuncCallExpContext ctx) {
      Token symbol = ctx.IDENT().getSymbol();
      Type type = currentScope.resolve(symbol.getText());
      if (type == null) {
        reporter.report(SemanticErrorReporter.UNDEFINED_FUNC, symbol.getLine(), symbol.getText());
        if (ctx.funcRParams() != null) {
          visitFuncRParams(ctx.funcRParams());
        }
        return List.of(UnknownType.instance);
      } else if (!(type instanceof FunctionType)) {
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
        if (!Objects.equals(fParamsType, rParamsType) && !rParamsType.contains(UnknownType.instance)) {
          reporter.report(SemanticErrorReporter.MISMATCHED_FUNC_PARAM, symbol.getLine(), symbol.getText());
          return List.of(UnknownType.instance);
        }
        return List.of(funcType.getRetType());
      }
    }

    @Override
    public List<Type> visitFuncRParams(SysYParser.FuncRParamsContext ctx) {
      List<Type> params = new ArrayList<>();
      for (SysYParser.ParamContext paramCtx : ctx.param()) {
        params.addAll(visitParam(paramCtx));
      }
      return params;
    }

    @Override
    public List<Type> visitNumberExp(SysYParser.NumberExpContext ctx) {
      return List.of(BasicType.INT);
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
      return visitBinaryOp((TerminalNode) ctx.getChild(1), ctx.exp());
    }

    @Override
    public List<Type> visitPlusMinusExp(SysYParser.PlusMinusExpContext ctx) {
      return visitBinaryOp((TerminalNode) ctx.getChild(1), ctx.exp());
    }

    @Override
    public List<Type> visitCond(SysYParser.CondContext ctx) {
      if (ctx.exp() != null) {
        return visit(ctx.exp());
      }
      return visitBinaryOp((TerminalNode) ctx.getChild(1), ctx.cond());
    }

    private List<Type> visitBinaryOp(TerminalNode child, List<? extends ParserRuleContext> exp) {
      Token symbol = child.getSymbol();
      for (ParserRuleContext expCtx : exp) {
        Type type = visit(expCtx).get(0);
        if (!Objects.equals(type, BasicType.INT)) {
          reporter.report(SemanticErrorReporter.INVALID_OP, symbol.getLine(), symbol.getText());
          return List.of(UnknownType.instance);
        }
      }
      return List.of(BasicType.INT);
    }

    @Override
    public List<Type> visitParensExp(SysYParser.ParensExpContext ctx) {
      return visit(ctx.exp());
    }

    @Override
    public List<Type> visitAssignmentStmt(SysYParser.AssignmentStmtContext ctx) {
      Token symbol = ctx.ASSIGN().getSymbol();
      List<Type> lhs = visitLVal(ctx.lVal());
      if (lhs.get(0) instanceof FunctionType) {
        reporter.report(SemanticErrorReporter.NOT_A_L_VAL, symbol.getLine(), symbol.getText());
        lhs = List.of(UnknownType.instance);
      }
      List<Type> rhs = visit(ctx.exp());
      if (!Objects.equals(lhs, rhs)) {
        reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
        return List.of(UnknownType.instance);
      }
      return lhs;
    }

    @Override
    public List<Type> visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
      Token symbol = ctx.RETURN().getSymbol();
      List<Type> retType = List.of(BasicType.VOID);
      if (ctx.exp() != null) {
        retType = visit(ctx.exp());
      }
      if (!Objects.equals(retType.get(0), currentRetType)) {
        reporter.report(SemanticErrorReporter.MISMATCHED_RET, symbol.getLine(), symbol.getText());
      }
      return null;
    }

    @Override
    public List<Type> visitBType(SysYParser.BTypeContext ctx) {
      return List.of(BasicType.INT);
    }

    @Override
    public List<Type> visitConstDecl(SysYParser.ConstDeclContext ctx) {
      Type base = visitBType(ctx.bType()).get(0);
      for (SysYParser.ConstDefContext defCtx : ctx.constDef()) {
        visitConstDef(defCtx, base);
      }
      return null;
    }

    public void visitConstDef(SysYParser.ConstDefContext ctx, Type base) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_VAR, symbol.getLine(), symbol.getText());
        return;
      }

      Type lhs = base;
      for (SysYParser.ConstExpContext expCtx : ctx.constExp()) {
        visitConstExp(expCtx);
        lhs = new ArrayType(lhs);
      }
      currentScope.define(symbol.getText(), lhs);

      Type rhs = visitConstInitVal(ctx.constInitVal()).get(0);
      if (!Objects.equals(lhs, rhs)) {
        reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
      }
    }

    @Override
    public List<Type> visitConstInitVal(SysYParser.ConstInitValContext ctx) {
      if (ctx.constExp() != null) {
        return visitConstExp(ctx.constExp());
      } else {
        ctx.constInitVal().forEach(this::visitConstInitVal);
        return List.of(ArrayType.defaultInstance);
      }
    }

    @Override
    public List<Type> visitVarDecl(SysYParser.VarDeclContext ctx) {
      Type base = visitBType(ctx.bType()).get(0);
      for (SysYParser.VarDefContext defCtx : ctx.varDef()) {
        visitVarDef(defCtx, base);
      }
      return null;
    }

    public void visitVarDef(SysYParser.VarDefContext ctx, Type base) {
      Token symbol = ctx.IDENT().getSymbol();
      if (currentScope.defined(symbol.getText())) {
        reporter.report(SemanticErrorReporter.REDEFINED_VAR, symbol.getLine(), symbol.getText());
        return;
      }

      Type lhs = base;
      for (SysYParser.ConstExpContext expCtx : ctx.constExp()) {
        visitConstExp(expCtx);
        lhs = new ArrayType(lhs);
      }
      currentScope.define(symbol.getText(), lhs);

      if (ctx.initVal() != null) {
        Type rhs = visitInitVal(ctx.initVal()).get(0);
        if (!Objects.equals(lhs, rhs)) {
          reporter.report(SemanticErrorReporter.MISMATCHED_ASSIGN, symbol.getLine(), symbol.getText());
        }
      }
    }

    @Override
    public List<Type> visitInitVal(SysYParser.InitValContext ctx) {
      if (ctx.exp() != null) {
        return visit(ctx.exp());
      } else {
        ctx.initVal().forEach(this::visitInitVal);
        return List.of(ArrayType.defaultInstance);
      }
    }
  }
}
