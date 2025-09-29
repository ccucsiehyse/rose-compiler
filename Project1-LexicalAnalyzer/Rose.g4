// The grammar for Rose language
grammar Rose;

// Parser rule
token : (BEGIN | DECLARE | ELSE | END | EXIT | FOR | IF | IN | INTEGER | IS | LOOP | PROCEDURE | READ | THEN | WRITE | ID | CONST | COLON | DOTDOT | SEMI | ADD | SUB | MUL | DIV | MOD | EQ | NEQ | GT | GTE | LT | LTE | AND | OR | NOT | ASSIGN | LPAREN | RPAREN )* ;

// Lexer rules
BEGIN    : 'begin' ;
DECLARE  : 'declare' ;
ELSE     : 'else' ;
END      : 'end' ;
EXIT     : 'exit' ;
FOR      : 'for' ;
IF       : 'if' ;
IN       : 'in' ;
INTEGER  : 'integer' ;
IS       : 'is' ;
LOOP     : 'loop' ;
PROCEDURE: 'procedure' ;
READ     : 'read' ;
THEN     : 'then' ;
WRITE    : 'write' ;

// Identifiers
ID : [A-Z_] [A-Z_0-9]* ;

// Integer constants
CONST : [1-9][0-9]* | '0' ;

// Operators
COLON : ':' ;
DOTDOT: '..' ;
SEMI  : ';' ;
ADD   : '+' ;
SUB   : '-' ;
MUL   : '*' ;
DIV   : '/' ;
MOD   : '%' ;
EQ    : '=' ;
NEQ   : '<>' ;
GT    : '>' ;
GTE   : '>=' ;
LT    : '<' ;
LTE   : '<=' ;
AND   : '&&' ;
OR    : '||' ;
NOT   : '!' ;
ASSIGN: ':=' ;
LPAREN: '(' ;
RPAREN: ')' ;

// Whitespace (ignored)
WHITESPACE : [ \t\r\n]+ -> skip ;

// Comments (ignored)
COMMENT : '//' ~[\r\n]* -> skip ;