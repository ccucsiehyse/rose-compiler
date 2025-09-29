grammar Rose;

@ members {
    int regCount = 0;
    int labelCount = 1;
    String allocateRegister(){
        return "\$t" + (regCount++);
    }
    void releaseRegister(){
        regCount--;
    }
    String newLabel(){
        return "L" + (labelCount++);
    }
}

// Parser rules
program : PROCEDURE IS DECLARE {
            System.out.println("\t.data");
          } variables BEGIN {
            System.out.println("\t.text\nmain:");
          } statements END SEMI ;

variables : variable variables | /* ε */ ;

variable : ID COLON INTEGER SEMI {
             System.out.println($ID.text + ":\t.word\t0");
           } ;

statements : statement statements | /* ε */ ;

statement : assignment_statement
          | if_statement
          | for_statement
          | exit_statement
          | read_statement
          | write_statement ;

assignment_statement : ID ASSIGN a=arith_expression SEMI {
                         String nreg = allocateRegister();
                         System.out.println("la\t" + nreg + ", " + $ID.text);
                         System.out.println("sw\t" + $a.reg + ", 0(" + nreg + ")");
                         releaseRegister();
                         releaseRegister();
                       } ;

if_statement : IF {
                 String tLabel = newLabel();
                 String fLabel = newLabel();
                 String endLabel = newLabel();  
               } bool_expression[tLabel, fLabel] THEN {
                 System.out.println(tLabel + ":");
               } statements {
                 System.out.println("b\t" + endLabel);
                 System.out.println(fLabel + ":");
               } else_statement SEMI {
                 System.out.println(endLabel + ":");
               } ;

else_statement : END IF
               | ELSE statements END IF ;

for_statement : FOR {
                  String startLabel = newLabel();
                  String bodyLabel = newLabel();
                  String endLabel = newLabel();
                } ID IN left=arith_expression {
                  String idReg = allocateRegister();
                  System.out.println("la\t" + idReg + ", " + $ID.text);
                  System.out.println("sw\t" + $left.reg + ", 0(" + idReg +")");
                  releaseRegister();
                  releaseRegister();
                } DOTDOT right=arith_expression {
                  idReg = allocateRegister();
                  System.out.println(startLabel + ":");
                  System.out.println("la\t" + idReg + ", " + $ID.text);
                  System.out.println("lw\t" + idReg + ", 0(" + idReg +")");
                  System.out.println("ble\t" + idReg + ", " + $right.reg + ", " + bodyLabel);
                  System.out.println("b\t" + endLabel);
                  System.out.println(bodyLabel + ":");
                  releaseRegister();
                  releaseRegister();
                } LOOP statements END FOR SEMI {
                  idReg = allocateRegister();
                  String immReg = allocateRegister();
                  System.out.println("la\t" + idReg + ", " + $ID.text);
                  System.out.println("lw\t" + idReg + ", 0(" + idReg + ")");
                  System.out.println("li\t" + immReg + ", 1");
                  System.out.println("add\t" + idReg + ", " + idReg + ", " + immReg);
                  releaseRegister();
                  String nReg = allocateRegister();
                  System.out.println("la\t" + nreg + ", " + $ID.text);
                  System.out.println("sw\t" + idReg + ", 0(" + nreg + ")");
                  System.out.println("b\t" + startLabel);

                  System.out.println(endLabel + ":");

                  releaseRegister();
                  releaseRegister();
                } ;

exit_statement : EXIT {
                   System.out.println("li \$v0, 10");
                   System.out.println("syscall");
                 } SEMI ;

read_statement : READ ID SEMI {
                   System.out.println("li \$v0, 5");
                   System.out.println("syscall");
                   String nreg = allocateRegister();
                   System.out.println("la\t" + nreg + ", " + $ID.text);
                   System.out.println("sw\t\$v0, 0(" + nreg + ")");
                   releaseRegister();
                 } ;

write_statement : WRITE a=arith_expression SEMI {
                    System.out.println("move\t\$a0, " + $a.reg);
                    System.out.println("li\t\$v0, 1");
                    System.out.println("syscall");
                    releaseRegister();
                  } ;

bool_expression[String tLabel, String fLabel]
    : bool_term[tLabel, fLabel] bool_expr_chain[tLabel, fLabel] ;

bool_expr_chain[String tLabel, String fLabel]
    : OR {
        System.out.println(fLabel + ":");
        String f = newLabel();
      } bool_term[tLabel, f] bool_expr_chain[tLabel, f]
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