parser grammar SysYParser ;

@header {
package SysY;
}

options {
    tokenVocab = SysYLexer;
}

program : (funcDef | decl)* EOF ;

decl : constDecl | varDecl ;

constDecl : CONST bType constDef (COMMA constDef)* SEMICOLON ;

bType : INT ;

constDef : IDENT (L_BRACKT constExp R_BRACKT)* ASSIGN constInitVal ;

constInitVal : constExp                                                 # ConstExpInitVal
             | L_BRACE (constInitVal (COMMA constInitVal)*)? R_BRACE    # ConstArrayInitVal
             ;

constExp : exp ;

varDecl : bType varDef (COMMA varDef)* SEMICOLON ;

varDef : IDENT (L_BRACKT constExp R_BRACKT)* (ASSIGN initVal)? ;

initVal : exp                                                           # ExpInitVal
        | L_BRACE (initVal (COMMA initVal)*)? R_BRACE                   # ArrayInitVal
        ;

funcDef : funcType IDENT L_PAREN funcFParams? R_PAREN block ;

funcType : VOID | INT ;

funcFParams : funcFParam (COMMA funcFParam)* ;

funcFParam : bType IDENT (L_BRACKT R_BRACKT (L_BRACKT exp R_BRACKT)*)? ;

block : L_BRACE (decl | stmt)* R_BRACE ;

stmt : exp? SEMICOLON                                                   # ExpStmt
     | lVal ASSIGN exp SEMICOLON                                        # AssignmentStmt
     | block                                                            # BlockStmt
     | IF L_PAREN cond R_PAREN ifStmt = stmt ELSE elseStmt = stmt       # IfElseStmt
     | IF L_PAREN cond R_PAREN stmt                                     # IfStmt
     | WHILE L_PAREN cond R_PAREN stmt                                  # WhileStmt
     | BREAK SEMICOLON                                                  # BreakStmt
     | CONTINUE SEMICOLON                                               # ContinueStmt
     | RETURN exp? SEMICOLON                                            # ReturnStmt
     ;

exp : number                                                            # NumberExp
    | lVal                                                              # LValExp
    | IDENT L_PAREN funcRParams? R_PAREN                                # FuncCallExp
    | L_PAREN exp R_PAREN                                               # ParensExp
    | unaryOp exp                                                       # UnaryOpExp
    | lhs = exp op = (MUL | DIV | MOD) rhs = exp                        # MulDivModExp
    | lhs = exp op = (PLUS | MINUS) rhs = exp                           # PlusMinusExp
    ;

cond : exp                                                              # ExpCond
     | lhs = cond op = (LT | GT | LE | GE) rhs = cond                   # LessOrGreaterCond
     | lhs = cond op = (EQ | NEQ) rhs = cond                            # EqualCond
     | lhs = cond AND rhs = cond                                        # AndCond
     | lhs = cond OR rhs = cond                                         # OrCond
     ;

lVal : IDENT (L_BRACKT exp R_BRACKT)* ;

number : DECIMAL_CONST | OCTONARY_CONST | HEX_CONST ;

unaryOp : PLUS | MINUS | NOT ;

funcRParams : param (COMMA param)* ;

param : exp ;