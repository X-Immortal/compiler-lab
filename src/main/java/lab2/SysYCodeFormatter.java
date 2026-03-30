package lab2;

import SysY.SysYLexer;
import SysY.SysYParser;
import SysY.SysYParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

public class SysYCodeFormatter {
  private final FormatterVisitor visitor = new FormatterVisitor();
  private final StringBuilder sb = new StringBuilder();
  private static final String INDENT = "    ";
  private int indentLevel = 0;

  public SysYCodeFormatter(ParseTree tree) {
    visitor.visit(tree);
  }

  public String getFormattedCode() {
    return sb.toString().trim();
  }

  private void addSpace() {
    sb.append(' ');
  }

  private void addToken(String token) {
    sb.append(token);
  }

  private void addIndent() {
    sb.append(String.valueOf(INDENT).repeat(indentLevel));
  }

  private void newLine() {
    sb.append('\n');
    addIndent();
  }

  private void increaseIndentLevel() {
    indentLevel++;
  }

  private void decreaseIndentLevel() {
    indentLevel--;
  }

  private void backspace() {
    sb.delete(sb.length() - INDENT.length(), sb.length());
  }

  private class FormatterVisitor extends SysYParserBaseVisitor<Void> {
    @Override
    public Void visitBlock(SysYParser.BlockContext ctx) {
      visitTerminal(ctx.L_BRACE());
      increaseIndentLevel();
      newLine();
      for (int i = 1; i < ctx.getChildCount() - 1; i++) {
        visit(ctx.getChild(i));
      }
      decreaseIndentLevel();
      backspace();
      visitTerminal(ctx.R_BRACE());
      newLine();
      return null;
    }

    @Override
    public Void visitFuncDef(SysYParser.FuncDefContext ctx) {
      newLine();
      for (int i = 0; i < ctx.getChildCount() - 1; i++) {
        visit(ctx.getChild(i));
      }
      addSpace();
      visitBlock(ctx.block());
      return null;
    }

    @Override
    public Void visitIfElseStmt(SysYParser.IfElseStmtContext ctx) {
      visitTerminal(ctx.IF());
      visitTerminal(ctx.L_PAREN());
      visitCond(ctx.cond());
      visitTerminal(ctx.R_PAREN());

      if (ctx.stmt(0) instanceof SysYParser.BlockStmtContext) {
        addSpace();
      } else {
        increaseIndentLevel();
        newLine();
      }
      visit(ctx.stmt(0));
      if (!(ctx.stmt(0) instanceof SysYParser.BlockStmtContext)) {
        decreaseIndentLevel();
        backspace();
      }

      if (ctx.ELSE() != null) {
        visitTerminal(ctx.ELSE());

        if (ctx.stmt(1) instanceof SysYParser.BlockStmtContext ||
          ctx.stmt(1) instanceof SysYParser.IfElseStmtContext) {
          addSpace();
        } else {
          increaseIndentLevel();
          newLine();
        }
        visit(ctx.stmt(1));
        if (!(ctx.stmt(1) instanceof SysYParser.BlockStmtContext) &&
          !(ctx.stmt(1) instanceof SysYParser.IfElseStmtContext)) {
          decreaseIndentLevel();
          backspace();
        }
      }
      return null;
    }

    @Override
    public Void visitReturnStmt(SysYParser.ReturnStmtContext ctx) {
      visitTerminal(ctx.RETURN());
      if (ctx.exp() != null) {
        addSpace();
        visit(ctx.exp());
      }
      visitTerminal(ctx.SEMICOLON());
      return null;
    }

    @Override
    public Void visitWhileStmt(SysYParser.WhileStmtContext ctx) {
      visitTerminal(ctx.WHILE());
      visitTerminal(ctx.L_PAREN());
      visitCond(ctx.cond());
      visitTerminal(ctx.R_PAREN());
      if (ctx.stmt() instanceof SysYParser.BlockStmtContext) {
        addSpace();
      } else {
        increaseIndentLevel();
        newLine();
      }
      visit(ctx.stmt());
      if (!(ctx.stmt() instanceof SysYParser.BlockStmtContext)) {
        decreaseIndentLevel();
        backspace();
      }
      return null;
    }

    @Override
    public Void visitPlusMinusExp(SysYParser.PlusMinusExpContext ctx) {
      visit(ctx.exp(0));
      addSpace();
      visit(ctx.getChild(1));
      addSpace();
      visit(ctx.exp(1));
      return null;
    }

    @Override
    public Void visitTerminal(TerminalNode node) {
      switch (node.getSymbol().getType()) {
        case SysYLexer.CONST:
        case SysYLexer.INT:
        case SysYLexer.VOID:
        case SysYLexer.IF:
        case SysYLexer.WHILE:
        case SysYLexer.COMMA:
          addToken(node.getText());
          addSpace();
          break;
        case SysYLexer.MUL:
        case SysYLexer.DIV:
        case SysYLexer.MOD:
        case SysYLexer.ASSIGN:
        case SysYLexer.EQ:
        case SysYLexer.NEQ:
        case SysYLexer.LT:
        case SysYLexer.GT:
        case SysYLexer.LE:
        case SysYLexer.GE:
        case SysYLexer.AND:
        case SysYLexer.OR:
          addSpace();
          addToken(node.getText());
          addSpace();
          break;
        case SysYLexer.SEMICOLON:
          addToken(node.getText());
          newLine();
          break;
        case SysYLexer.EOF:
          break;
        default:
          addToken(node.getText());
      }
      return null;
    }
  }
}
