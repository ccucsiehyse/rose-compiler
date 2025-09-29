grammar Rose;

@members {
    // java.util.Map<String, String> symbolTable = new java.util.HashMap<>();
    int regCount = 0;
    int labelCount = 1;
    String allocateRegister() {
        if (regCount >= 10) throw new RuntimeException("Out of registers");
        return "\$t" + (regCount++);
    }
    void releaseRegister() {
        if (regCount > 0) regCount--;
    }
    String newLabel() {
        return "L" + (labelCount++);
    }
}

program 
    : PROCEDURE IS {
        System.out.println("# variables");
        System.out.println("\t.data");
      } 
      DECLARE variables {
        System.out.println("\n# begin function");
        System.out.println("\t.text\nmain:");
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
    | if_statement
    | for_statement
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

//////////////////////////////////////////////////////////////////////////////////////////////////////
// new Area 

if_statement 
    : IF {
        System.out.println("# if");
      } b=bool_expression THEN {
        System.out.println($b.true + ": # then");
      } statements {
        String end = newLabel();
        System.out.println("\tb   \t" + end);
      } else_statement[$b.false, end] SEMI
    ;

else_statement[String aFalse, String end]
    : END IF {
        System.out.println(aFalse + ": # else");
        System.out.println(end + ": # end if");
      }
    | ELSE {
        System.out.println(aFalse + ": # else");
      } statements END IF {
        System.out.println(end + ": # end if");
      }
    ;

for_statement 
    : FOR ID IN left=arith_expression {
        // init ID
        String addrReg = allocateRegister();
        System.out.println("\tla  \t" + addrReg + ", " + $ID.text);
        System.out.println("\tsw  \t" + $left.reg + ", 0(" + addrReg + ")");
        releaseRegister(); // 釋放 address register
        releaseRegister(); // 釋放 expression register

        // loop init in each iteration
        String start = newLabel();
        String body = newLabel();
        String end = newLabel();
        // start label
        System.out.println(start + ": # for");
        // load ID
        String idReg = allocateRegister();
        System.out.println("\tla  \t" + idReg + ", " + $ID.text);
        System.out.println("\tlw  \t" + idReg + ", 0(" + idReg + ")");
      } DOTDOT right=arith_expression LOOP {
        // compare ID vs right
        System.out.println("\tble \t" + idReg + ", " + $right.reg + ", " + body);
        System.out.println("\tb   \t" + end);
        System.out.println(body + ": # for body");
        // release
        releaseRegister();
        releaseRegister();
      } statements END FOR SEMI {
        // load ID
        String fstReg = allocateRegister();
        System.out.println("\tla  \t" + fstReg + ", " + $ID.text);
        System.out.println("\tlw  \t" + fstReg + ", 0(" + fstReg + ")");
        // add 1
        String secReg = allocateRegister();
        System.out.println("\tli  \t" + secReg + ", 1");
        System.out.println("\tadd \t" + fstReg + ", " + fstReg + ", " + secReg);
        releaseRegister();
        // write ID
        idReg = allocateRegister();
        System.out.println("\tla  \t" + idReg + ", " + $ID.text);
        System.out.println("\tsw  \t" + fstReg + ", 0(" + idReg + ")");
        // branch to start & end label
        System.out.println("\tb   \t" + start);
        System.out.println(end + ": # end for");
        // release
        releaseRegister();
        releaseRegister();
      }
    ;

bool_expression returns [String true, String false]
    : {
        $true = newLabel();
        $false = newLabel();
      } left=bool_term[$true, $false] rest=bool_expr_chain[$left.true, $left.false] {
        $true = $rest.true;
        $false = $rest.false;
      }
    ;

bool_expr_chain[String aTrue, String aFalse] returns [String true, String false]
    : OR {
        System.out.println(aFalse + ":");
        $false = newLabel();
      } right=bool_term[aTrue, $false] rest=bool_expr_chain[$right.true, $right.false] {
        $true = $rest.true;
        $false = $rest.false;
      }
    | /* ε */ {
        $true = aTrue;
        $false = aFalse;
      }
    ;

bool_term[String aTrue, String aFalse] returns [String true, String false]
    : left=bool_factor[aTrue, aFalse] rest=bool_term_chain[$left.true, $left.false] {
        $true = $rest.true;
        $false = $rest.false;
      }
    ;

bool_term_chain[String aTrue, String aFalse] returns [String true, String false]
    : AND {
        System.out.println(aTrue + ":");
        $true = newLabel();
      } right=bool_factor[$true, aFalse] rest=bool_term_chain[$right.true, $right.false] {
        $true = $rest.true;
        $false = $rest.false;
      }
    | /* ε */ {
        $true = aTrue;
        $false = aFalse;
      }
    ;

bool_factor[String aTrue, String aFalse] returns [String true, String false]
    : NOT b=bool_primary {
        System.out.println($b.code + aFalse);
        System.out.println("\tb   \t" + aTrue);
        $true = aTrue;
        $false = aFalse;
      }
    | b=bool_primary {
        System.out.println($b.code + aTrue);
        System.out.println("\tb   \t" + aFalse);
        $true = aTrue;
        $false = aFalse;
      }
    ;

bool_primary returns [String code]
    : left=arith_expression op=relation_op right=arith_expression {
        $code = $op.text + $left.reg + ", " + $right.reg + ", ";
        releaseRegister();
        releaseRegister();
      }
    ;

relation_op returns [String text]
    : EQ  { $text = "\tbeq \t"; }
    | NEQ { $text = "\tbne \t"; }
    | GT  { $text = "\tbgt \t"; }
    | GTE { $text = "\tbge \t"; }
    | LT  { $text = "\tblt \t"; }
    | LTE { $text = "\tble \t"; }
    ;

//////////////////////////////////////////////////////////////////////////////////////////////////////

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
        System.out.println("\tneg \t" + $prim.reg + ", " + $prim.reg);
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