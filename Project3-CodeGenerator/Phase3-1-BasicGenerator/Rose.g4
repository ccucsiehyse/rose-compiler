grammar Rose;

@members {
    // java.util.Map<String, String> symbolTable = new java.util.HashMap<>();
    int regCount = 0;
    String allocateRegister() {
        if (regCount >= 10) throw new RuntimeException("Out of registers");
        return "\$t" + (regCount++);
    }
    void releaseRegister() {
        if (regCount > 0) regCount--;
    }
}

program 
    : PROCEDURE IS {
        System.out.println("\t.data");
      } 
      DECLARE variables {
        System.out.println("\n\t.text\nmain:");
      }
      BEGIN statements END SEMI 
    ;

variables 
    : variable variables 
    | /* ε */
    ;

variable 
    : ID COLON INTEGER SEMI {
        // symbolTable.put($ID.text, $ID.text);
        System.out.println($ID.text + ":\t.word \t0");
      }
    ;

statements 
    : statement statements 
    | /* ε */
    ;

statement 
    : assignment_statement
    | exit_statement
    | read_statement
    | write_statement
    ;

assignment_statement 
    : ID ASSIGN arith_expression SEMI {
        String addrReg = allocateRegister();
        System.out.println("\tla  \t" + addrReg + ", " + $ID.text);
        System.out.println("\tsw  \t" + $arith_expression.reg + ", 0(" + addrReg + ")");
        releaseRegister(); // 釋放 address register
        releaseRegister(); // 釋放 expression register
      }
    ;

read_statement 
    : READ ID SEMI {
        System.out.println("\tli  \t\$v0, 5\t\t# read " + $ID.text);
        System.out.println("\tsyscall");
        String r = allocateRegister();
        System.out.println("\tla  \t" + r + ", " + $ID.text);
        System.out.println("\tsw  \t\$v0, 0(" + r + ")");
        releaseRegister();
      }
    ;

write_statement 
    : WRITE arith_expression SEMI {
        System.out.println("\tmove \t\$a0, " + $arith_expression.reg);
        System.out.println("\tli  \t\$v0, 1");
        System.out.println("\tsyscall");
        releaseRegister();
      }
    ;

exit_statement 
    : EXIT SEMI {
        System.out.println("\tli  \t\$v0, 10\t\t# exit;");
        System.out.println("\tsyscall");
      }
    ;

arith_expression returns [String reg]
    : left=arith_term arith_expr_chain[$left.reg] { $reg = $arith_expr_chain.reg; }
    ;

arith_expr_chain[String acc] returns [String reg]
    : ADD right=arith_term {
        System.out.println("\tadd \t" + acc + ", " + acc + ", " + $right.reg);
        releaseRegister();
      } result=arith_expr_chain[acc] {
        $reg = $result.reg;
      }
    | SUB right=arith_term {
        System.out.println("\tsub \t" + acc + ", " + acc + ", " + $right.reg);
        releaseRegister();
      } result=arith_expr_chain[acc] {
        $reg = $result.reg;
      }
    | /* ε */ { $reg = acc; }
    ;

arith_term returns [String reg]
    : left=arith_factor arith_term_chain[$left.reg] { $reg = $arith_term_chain.reg; }
    ;

arith_term_chain[String acc] returns [String reg]
    : MUL right=arith_factor {
        System.out.println("\tmul \t" + acc + ", " + acc + ", " + $right.reg);
        releaseRegister();
      } result=arith_term_chain[acc] {
        $reg = $result.reg;
      }
    | DIV right=arith_factor {
        System.out.println("\tdiv \t" + acc + ", " + acc + ", " + $right.reg);
        releaseRegister();
      } result=arith_term_chain[acc] {
        $reg = $result.reg;
      }
    | MOD right=arith_factor {
        System.out.println("\trem \t" + acc + ", " + acc + ", " + $right.reg);
        releaseRegister();
      } result=arith_term_chain[acc] {
        $reg = $result.reg;
      }
    | /* ε */ { $reg = acc; }
    ;

arith_factor returns [String reg]
    : SUB prim=arith_primary {
        String r = allocateRegister();
        System.out.println("\tli  \t" + r + ", 0");
        System.out.println("\tsub \t" + $prim.reg + ", " + r + ", " + $prim.reg);
        releaseRegister();
        $reg = $prim.reg;
      }
    | prim=arith_primary { $reg = $prim.reg; }
    ;

arith_primary returns [String reg]
    : CONST {
        String r = allocateRegister();
        System.out.println("\tli  \t" + r + ", " + $CONST.text);
        $reg = r;
      }
    | ID {
        String r = allocateRegister();
        System.out.println("\tla  \t" + r + ", " + $ID.text);
        System.out.println("\tlw  \t" + r + ", 0(" + r + ")");
        $reg = r;
      }
    | LPAREN e=arith_expression RPAREN { $reg = $e.reg; }
    ;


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

ID : [A-Z_] [A-Z_0-9]* ;
CONST : [1-9][0-9]* | '0' ;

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

WHITESPACE : [ \t\r\n]+ -> skip ;
COMMENT : '//' ~[\r\n]* -> skip ;