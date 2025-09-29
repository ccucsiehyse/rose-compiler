grammar Rose;

// Parser rules
program : PROCEDURE IS DECLARE variables BEGIN statements END SEMI ;
variables : variable variables | /* ε */ ;
variable : ID COLON INTEGER SEMI ;
statements : statement statements | /* ε */ ;
statement : assignment_statement
          | if_statement
          | for_statement
          | exit_statement
          | read_statement
          | write_statement ;
assignment_statement : ID ASSIGN arith_expression SEMI ;
if_statement : IF bool_expression THEN statements else_statement SEMI ;
else_statement : END IF
               | ELSE statements END IF ;
for_statement : FOR ID IN arith_expression DOTDOT arith_expression LOOP statements END FOR SEMI ;
exit_statement : EXIT SEMI ;
read_statement : READ ID SEMI ;
write_statement : WRITE arith_expression SEMI ;
bool_expression : bool_term bool_expr_chain ;
bool_expr_chain : OR bool_term bool_expr_chain
                | /* ε */ ;
bool_term : bool_factor bool_term_chain ;
bool_term_chain : AND bool_factor bool_term_chain
                | /* ε */ ;
bool_factor : NOT bool_primary
            | bool_primary ;
bool_primary : arith_expression relation_op arith_expression ;
relation_op : EQ | NEQ | GT | GTE | LT | LTE ;
arith_expression : arith_term arith_expr_chain ;
arith_expr_chain : ADD arith_term arith_expr_chain
                 | SUB arith_term arith_expr_chain
                 | /* ε */ ;
arith_term : arith_factor arith_term_chain ;
arith_term_chain : MUL arith_factor arith_term_chain
                 | DIV arith_factor arith_term_chain
                 | MOD arith_factor arith_term_chain
                 | /* ε */ ;
arith_factor : SUB arith_primary
             | arith_primary ;
arith_primary : CONST
              | ID
              | LPAREN arith_expression RPAREN ;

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