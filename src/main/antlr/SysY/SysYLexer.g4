lexer grammar SysYLexer;

@header {
package SysY;
}

CONST : 'const' ;
INT : 'int' ;
VOID : 'void' ;
IF : 'if' ;
ELSE : 'else' ;
WHILE : 'while' ;
BREAK : 'break' ;
CONTINUE : 'continue' ;
RETURN : 'return' ;

PLUS : '+' ;
MINUS : '-' ;
MUL : '*' ;
DIV : '/' ;
MOD : '%' ;
ASSIGN : '=' ;
EQ : '==' ;
NEQ : '!=' ;
LT : '<' ;
GT : '>' ;
LE : '<=' ;
GE : '>=' ;
NOT : '!' ;
AND : '&&' ;
OR : '||' ;
L_PAREN : '(' ;
R_PAREN : ')' ;
L_BRACE : '{' ;
R_BRACE : '}' ;
L_BRACKT : '[' ;
R_BRACKT : ']' ;
COMMA : ',' ;
SEMICOLON : ';' ;

IDENT : ('_' | LETTER) WORD* ;

DECIMAL_CONST : '0' | NONZERO DIGIT* ;
OCTONARY_CONST : '0' OCT_DIGIT+ ;
HEX_CONST : '0' HEX_PREFIX HEX_DIGIT+ ;

WS : [ \t\r\n]+ -> skip ;
LINE_COMMENT : '//' .*? '\n' -> skip ;
MULTILINE_COMMENT : '/*' .*? '*/' -> skip ;

fragment LETTER : [a-zA-Z] ;
fragment DIGIT : [0-9] ;
fragment WORD : '_' | LETTER | DIGIT ;
fragment NONZERO : [1-9] ;
fragment OCT_DIGIT : [0-7] ;
fragment HEX_DIGIT : [0-9a-fA-F] ;
fragment HEX_PREFIX : [xX] ;