// Generated from Rose.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class RoseParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BEGIN=1, DECLARE=2, ELSE=3, END=4, EXIT=5, FOR=6, IF=7, IN=8, INTEGER=9, 
		IS=10, LOOP=11, PROCEDURE=12, READ=13, THEN=14, WRITE=15, ID=16, CONST=17, 
		COLON=18, DOTDOT=19, SEMI=20, ADD=21, SUB=22, MUL=23, DIV=24, MOD=25, 
		EQ=26, NEQ=27, GT=28, GTE=29, LT=30, LTE=31, AND=32, OR=33, NOT=34, ASSIGN=35, 
		LPAREN=36, RPAREN=37, WHITESPACE=38, COMMENT=39;
	public static final int
		RULE_program = 0, RULE_variables = 1, RULE_variable = 2, RULE_statements = 3, 
		RULE_statement = 4, RULE_assignment_statement = 5, RULE_read_statement = 6, 
		RULE_write_statement = 7, RULE_exit_statement = 8, RULE_if_statement = 9, 
		RULE_else_statement = 10, RULE_for_statement = 11, RULE_bool_expression = 12, 
		RULE_bool_expr_chain = 13, RULE_bool_term = 14, RULE_bool_term_chain = 15, 
		RULE_bool_factor = 16, RULE_bool_primary = 17, RULE_relation_op = 18, 
		RULE_arith_expression = 19, RULE_arith_expr_chain = 20, RULE_arith_term = 21, 
		RULE_arith_term_chain = 22, RULE_arith_factor = 23, RULE_arith_primary = 24;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variables", "variable", "statements", "statement", "assignment_statement", 
			"read_statement", "write_statement", "exit_statement", "if_statement", 
			"else_statement", "for_statement", "bool_expression", "bool_expr_chain", 
			"bool_term", "bool_term_chain", "bool_factor", "bool_primary", "relation_op", 
			"arith_expression", "arith_expr_chain", "arith_term", "arith_term_chain", 
			"arith_factor", "arith_primary"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'begin'", "'declare'", "'else'", "'end'", "'exit'", "'for'", "'if'", 
			"'in'", "'integer'", "'is'", "'loop'", "'procedure'", "'read'", "'then'", 
			"'write'", null, null, "':'", "'..'", "';'", "'+'", "'-'", "'*'", "'/'", 
			"'%'", "'='", "'<>'", "'>'", "'>='", "'<'", "'<='", "'&&'", "'||'", "'!'", 
			"':='", "'('", "')'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BEGIN", "DECLARE", "ELSE", "END", "EXIT", "FOR", "IF", "IN", "INTEGER", 
			"IS", "LOOP", "PROCEDURE", "READ", "THEN", "WRITE", "ID", "CONST", "COLON", 
			"DOTDOT", "SEMI", "ADD", "SUB", "MUL", "DIV", "MOD", "EQ", "NEQ", "GT", 
			"GTE", "LT", "LTE", "AND", "OR", "NOT", "ASSIGN", "LPAREN", "RPAREN", 
			"WHITESPACE", "COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Rose.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    // java.util.Map<String, String> symbolTable = new java.util.HashMap<>();
	    int regCount = 0;
	    int labelCount = 1;
	    String allocateRegister() {
	        if (regCount >= 10) throw new RuntimeException("Out of registers");
	        return "$t" + (regCount++);
	    }
	    void releaseRegister() {
	        if (regCount > 0) regCount--;
	    }
	    String newLabel() {
	        return "L" + (labelCount++);
	    }

	public RoseParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode PROCEDURE() { return getToken(RoseParser.PROCEDURE, 0); }
		public TerminalNode IS() { return getToken(RoseParser.IS, 0); }
		public TerminalNode DECLARE() { return getToken(RoseParser.DECLARE, 0); }
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public TerminalNode BEGIN() { return getToken(RoseParser.BEGIN, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public TerminalNode END() { return getToken(RoseParser.END, 0); }
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(PROCEDURE);
			setState(51);
			match(IS);

			        System.out.println("# variables");
			        System.out.println("\t.data");
			      
			setState(53);
			match(DECLARE);
			setState(54);
			variables();

			        System.out.println("\n# begin function");
			        System.out.println("\t.text\nmain:");
			      
			setState(56);
			match(BEGIN);
			setState(57);
			statements();
			setState(58);
			match(END);
			setState(59);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariablesContext extends ParserRuleContext {
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public VariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitVariables(this);
		}
	}

	public final VariablesContext variables() throws RecognitionException {
		VariablesContext _localctx = new VariablesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variables);
		try {
			setState(65);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(61);
				variable();
				setState(62);
				variables();
				}
				break;
			case BEGIN:
				enterOuterAlt(_localctx, 2);
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableContext extends ParserRuleContext {
		public Token ID;
		public TerminalNode ID() { return getToken(RoseParser.ID, 0); }
		public TerminalNode COLON() { return getToken(RoseParser.COLON, 0); }
		public TerminalNode INTEGER() { return getToken(RoseParser.INTEGER, 0); }
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitVariable(this);
		}
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_variable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			((VariableContext)_localctx).ID = match(ID);
			setState(68);
			match(COLON);
			setState(69);
			match(INTEGER);
			setState(70);
			match(SEMI);

			        // symbolTable.put((((VariableContext)_localctx).ID!=null?((VariableContext)_localctx).ID.getText():null), (((VariableContext)_localctx).ID!=null?((VariableContext)_localctx).ID.getText():null));
			        System.out.println((((VariableContext)_localctx).ID!=null?((VariableContext)_localctx).ID.getText():null) + ":\t.word \t0");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementsContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterStatements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitStatements(this);
		}
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statements);
		try {
			setState(77);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case EXIT:
			case FOR:
			case IF:
			case READ:
			case WRITE:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(73);
				statement();
				setState(74);
				statements();
				}
				break;
			case ELSE:
			case END:
				enterOuterAlt(_localctx, 2);
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public Assignment_statementContext assignment_statement() {
			return getRuleContext(Assignment_statementContext.class,0);
		}
		public If_statementContext if_statement() {
			return getRuleContext(If_statementContext.class,0);
		}
		public For_statementContext for_statement() {
			return getRuleContext(For_statementContext.class,0);
		}
		public Exit_statementContext exit_statement() {
			return getRuleContext(Exit_statementContext.class,0);
		}
		public Read_statementContext read_statement() {
			return getRuleContext(Read_statementContext.class,0);
		}
		public Write_statementContext write_statement() {
			return getRuleContext(Write_statementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitStatement(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_statement);
		try {
			setState(85);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(79);
				assignment_statement();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				if_statement();
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 3);
				{
				setState(81);
				for_statement();
				}
				break;
			case EXIT:
				enterOuterAlt(_localctx, 4);
				{
				setState(82);
				exit_statement();
				}
				break;
			case READ:
				enterOuterAlt(_localctx, 5);
				{
				setState(83);
				read_statement();
				}
				break;
			case WRITE:
				enterOuterAlt(_localctx, 6);
				{
				setState(84);
				write_statement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Assignment_statementContext extends ParserRuleContext {
		public Token ID;
		public Arith_expressionContext arith_expression;
		public TerminalNode ID() { return getToken(RoseParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(RoseParser.ASSIGN, 0); }
		public Arith_expressionContext arith_expression() {
			return getRuleContext(Arith_expressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public Assignment_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterAssignment_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitAssignment_statement(this);
		}
	}

	public final Assignment_statementContext assignment_statement() throws RecognitionException {
		Assignment_statementContext _localctx = new Assignment_statementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assignment_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			((Assignment_statementContext)_localctx).ID = match(ID);
			setState(88);
			match(ASSIGN);
			setState(89);
			((Assignment_statementContext)_localctx).arith_expression = arith_expression();
			setState(90);
			match(SEMI);

			        String addrReg = allocateRegister();
			        System.out.println("\tla  \t" + addrReg + ", " + (((Assignment_statementContext)_localctx).ID!=null?((Assignment_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tsw  \t" + ((Assignment_statementContext)_localctx).arith_expression.reg + ", 0(" + addrReg + ")");
			        releaseRegister(); // 釋放 address register
			        releaseRegister(); // 釋放 expression register
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Read_statementContext extends ParserRuleContext {
		public Token ID;
		public TerminalNode READ() { return getToken(RoseParser.READ, 0); }
		public TerminalNode ID() { return getToken(RoseParser.ID, 0); }
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public Read_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_read_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterRead_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitRead_statement(this);
		}
	}

	public final Read_statementContext read_statement() throws RecognitionException {
		Read_statementContext _localctx = new Read_statementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_read_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(READ);
			setState(94);
			((Read_statementContext)_localctx).ID = match(ID);
			setState(95);
			match(SEMI);

			        System.out.println("\tli  \t$v0, 5\t\t# read " + (((Read_statementContext)_localctx).ID!=null?((Read_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tsyscall");
			        String r = allocateRegister();
			        System.out.println("\tla  \t" + r + ", " + (((Read_statementContext)_localctx).ID!=null?((Read_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tsw  \t$v0, 0(" + r + ")");
			        releaseRegister();
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Write_statementContext extends ParserRuleContext {
		public Arith_expressionContext arith_expression;
		public TerminalNode WRITE() { return getToken(RoseParser.WRITE, 0); }
		public Arith_expressionContext arith_expression() {
			return getRuleContext(Arith_expressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public Write_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_write_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterWrite_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitWrite_statement(this);
		}
	}

	public final Write_statementContext write_statement() throws RecognitionException {
		Write_statementContext _localctx = new Write_statementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_write_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(98);
			match(WRITE);
			setState(99);
			((Write_statementContext)_localctx).arith_expression = arith_expression();
			setState(100);
			match(SEMI);

			        System.out.println("\tmove \t$a0, " + ((Write_statementContext)_localctx).arith_expression.reg);
			        System.out.println("\tli  \t$v0, 1");
			        System.out.println("\tsyscall");
			        releaseRegister();
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Exit_statementContext extends ParserRuleContext {
		public TerminalNode EXIT() { return getToken(RoseParser.EXIT, 0); }
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public Exit_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exit_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterExit_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitExit_statement(this);
		}
	}

	public final Exit_statementContext exit_statement() throws RecognitionException {
		Exit_statementContext _localctx = new Exit_statementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_exit_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			match(EXIT);
			setState(104);
			match(SEMI);

			        System.out.println("\tli  \t$v0, 10\t\t# exit;");
			        System.out.println("\tsyscall");
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class If_statementContext extends ParserRuleContext {
		public Bool_expressionContext b;
		public TerminalNode IF() { return getToken(RoseParser.IF, 0); }
		public TerminalNode THEN() { return getToken(RoseParser.THEN, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public Else_statementContext else_statement() {
			return getRuleContext(Else_statementContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public Bool_expressionContext bool_expression() {
			return getRuleContext(Bool_expressionContext.class,0);
		}
		public If_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_if_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterIf_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitIf_statement(this);
		}
	}

	public final If_statementContext if_statement() throws RecognitionException {
		If_statementContext _localctx = new If_statementContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_if_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(107);
			match(IF);

			        System.out.println("# if");
			      
			setState(109);
			((If_statementContext)_localctx).b = bool_expression();
			setState(110);
			match(THEN);

			        System.out.println(((If_statementContext)_localctx).b.true_ + ": # then");
			      
			setState(112);
			statements();

			        String end = newLabel();
			        System.out.println("\tb   \t" + end);
			      
			setState(114);
			else_statement(((If_statementContext)_localctx).b.false_, end);
			setState(115);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Else_statementContext extends ParserRuleContext {
		public String aFalse;
		public String end;
		public TerminalNode END() { return getToken(RoseParser.END, 0); }
		public TerminalNode IF() { return getToken(RoseParser.IF, 0); }
		public TerminalNode ELSE() { return getToken(RoseParser.ELSE, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public Else_statementContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Else_statementContext(ParserRuleContext parent, int invokingState, String aFalse, String end) {
			super(parent, invokingState);
			this.aFalse = aFalse;
			this.end = end;
		}
		@Override public int getRuleIndex() { return RULE_else_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterElse_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitElse_statement(this);
		}
	}

	public final Else_statementContext else_statement(String aFalse,String end) throws RecognitionException {
		Else_statementContext _localctx = new Else_statementContext(_ctx, getState(), aFalse, end);
		enterRule(_localctx, 20, RULE_else_statement);
		try {
			setState(127);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case END:
				enterOuterAlt(_localctx, 1);
				{
				setState(117);
				match(END);
				setState(118);
				match(IF);

				        System.out.println(aFalse + ": # else");
				        System.out.println(end + ": # end if");
				      
				}
				break;
			case ELSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(120);
				match(ELSE);

				        System.out.println(aFalse + ": # else");
				      
				setState(122);
				statements();
				setState(123);
				match(END);
				setState(124);
				match(IF);

				        System.out.println(end + ": # end if");
				      
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class For_statementContext extends ParserRuleContext {
		public Token ID;
		public Arith_expressionContext left;
		public Arith_expressionContext right;
		public List<TerminalNode> FOR() { return getTokens(RoseParser.FOR); }
		public TerminalNode FOR(int i) {
			return getToken(RoseParser.FOR, i);
		}
		public TerminalNode ID() { return getToken(RoseParser.ID, 0); }
		public TerminalNode IN() { return getToken(RoseParser.IN, 0); }
		public TerminalNode DOTDOT() { return getToken(RoseParser.DOTDOT, 0); }
		public TerminalNode LOOP() { return getToken(RoseParser.LOOP, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public TerminalNode END() { return getToken(RoseParser.END, 0); }
		public TerminalNode SEMI() { return getToken(RoseParser.SEMI, 0); }
		public List<Arith_expressionContext> arith_expression() {
			return getRuleContexts(Arith_expressionContext.class);
		}
		public Arith_expressionContext arith_expression(int i) {
			return getRuleContext(Arith_expressionContext.class,i);
		}
		public For_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_for_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterFor_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitFor_statement(this);
		}
	}

	public final For_statementContext for_statement() throws RecognitionException {
		For_statementContext _localctx = new For_statementContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_for_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			match(FOR);
			setState(130);
			((For_statementContext)_localctx).ID = match(ID);
			setState(131);
			match(IN);
			setState(132);
			((For_statementContext)_localctx).left = arith_expression();

			        // init ID
			        String addrReg = allocateRegister();
			        System.out.println("\tla  \t" + addrReg + ", " + (((For_statementContext)_localctx).ID!=null?((For_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tsw  \t" + ((For_statementContext)_localctx).left.reg + ", 0(" + addrReg + ")");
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
			        System.out.println("\tla  \t" + idReg + ", " + (((For_statementContext)_localctx).ID!=null?((For_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tlw  \t" + idReg + ", 0(" + idReg + ")");
			      
			setState(134);
			match(DOTDOT);
			setState(135);
			((For_statementContext)_localctx).right = arith_expression();
			setState(136);
			match(LOOP);

			        // compare ID vs right
			        System.out.println("\tble \t" + idReg + ", " + ((For_statementContext)_localctx).right.reg + ", " + body);
			        System.out.println("\tb   \t" + end);
			        System.out.println(body + ": # for body");
			        // release
			        releaseRegister();
			        releaseRegister();
			      
			setState(138);
			statements();
			setState(139);
			match(END);
			setState(140);
			match(FOR);
			setState(141);
			match(SEMI);

			        // load ID
			        String fstReg = allocateRegister();
			        System.out.println("\tla  \t" + fstReg + ", " + (((For_statementContext)_localctx).ID!=null?((For_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tlw  \t" + fstReg + ", 0(" + fstReg + ")");
			        // add 1
			        String secReg = allocateRegister();
			        System.out.println("\tli  \t" + secReg + ", 1");
			        System.out.println("\tadd \t" + fstReg + ", " + fstReg + ", " + secReg);
			        releaseRegister();
			        // write ID
			        idReg = allocateRegister();
			        System.out.println("\tla  \t" + idReg + ", " + (((For_statementContext)_localctx).ID!=null?((For_statementContext)_localctx).ID.getText():null));
			        System.out.println("\tsw  \t" + fstReg + ", 0(" + idReg + ")");
			        // branch to start & end label
			        System.out.println("\tb   \t" + start);
			        System.out.println(end + ": # end for");
			        // release
			        releaseRegister();
			        releaseRegister();
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_expressionContext extends ParserRuleContext {
		public String true_;
		public String false_;
		public Bool_termContext left;
		public Bool_expr_chainContext rest;
		public Bool_termContext bool_term() {
			return getRuleContext(Bool_termContext.class,0);
		}
		public Bool_expr_chainContext bool_expr_chain() {
			return getRuleContext(Bool_expr_chainContext.class,0);
		}
		public Bool_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bool_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_expression(this);
		}
	}

	public final Bool_expressionContext bool_expression() throws RecognitionException {
		Bool_expressionContext _localctx = new Bool_expressionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_bool_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{

			        ((Bool_expressionContext)_localctx).true_ =  newLabel();
			        ((Bool_expressionContext)_localctx).false_ =  newLabel();
			      
			setState(145);
			((Bool_expressionContext)_localctx).left = bool_term(_localctx.true_, _localctx.false_);
			setState(146);
			((Bool_expressionContext)_localctx).rest = bool_expr_chain(((Bool_expressionContext)_localctx).left.true_, ((Bool_expressionContext)_localctx).left.false_);

			        ((Bool_expressionContext)_localctx).true_ =  ((Bool_expressionContext)_localctx).rest.true_;
			        ((Bool_expressionContext)_localctx).false_ =  ((Bool_expressionContext)_localctx).rest.false_;
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_expr_chainContext extends ParserRuleContext {
		public String aTrue;
		public String aFalse;
		public String true_;
		public String false_;
		public Bool_termContext right;
		public Bool_expr_chainContext rest;
		public TerminalNode OR() { return getToken(RoseParser.OR, 0); }
		public Bool_termContext bool_term() {
			return getRuleContext(Bool_termContext.class,0);
		}
		public Bool_expr_chainContext bool_expr_chain() {
			return getRuleContext(Bool_expr_chainContext.class,0);
		}
		public Bool_expr_chainContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Bool_expr_chainContext(ParserRuleContext parent, int invokingState, String aTrue, String aFalse) {
			super(parent, invokingState);
			this.aTrue = aTrue;
			this.aFalse = aFalse;
		}
		@Override public int getRuleIndex() { return RULE_bool_expr_chain; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_expr_chain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_expr_chain(this);
		}
	}

	public final Bool_expr_chainContext bool_expr_chain(String aTrue,String aFalse) throws RecognitionException {
		Bool_expr_chainContext _localctx = new Bool_expr_chainContext(_ctx, getState(), aTrue, aFalse);
		enterRule(_localctx, 26, RULE_bool_expr_chain);
		try {
			setState(156);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OR:
				enterOuterAlt(_localctx, 1);
				{
				setState(149);
				match(OR);

				        System.out.println(aFalse + ":");
				        ((Bool_expr_chainContext)_localctx).false_ =  newLabel();
				      
				setState(151);
				((Bool_expr_chainContext)_localctx).right = bool_term(aTrue, _localctx.false_);
				setState(152);
				((Bool_expr_chainContext)_localctx).rest = bool_expr_chain(((Bool_expr_chainContext)_localctx).right.true_, ((Bool_expr_chainContext)_localctx).right.false_);

				        ((Bool_expr_chainContext)_localctx).true_ =  ((Bool_expr_chainContext)_localctx).rest.true_;
				        ((Bool_expr_chainContext)_localctx).false_ =  ((Bool_expr_chainContext)_localctx).rest.false_;
				      
				}
				break;
			case THEN:
				enterOuterAlt(_localctx, 2);
				{

				        ((Bool_expr_chainContext)_localctx).true_ =  aTrue;
				        ((Bool_expr_chainContext)_localctx).false_ =  aFalse;
				      
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_termContext extends ParserRuleContext {
		public String aTrue;
		public String aFalse;
		public String true_;
		public String false_;
		public Bool_factorContext left;
		public Bool_term_chainContext rest;
		public Bool_factorContext bool_factor() {
			return getRuleContext(Bool_factorContext.class,0);
		}
		public Bool_term_chainContext bool_term_chain() {
			return getRuleContext(Bool_term_chainContext.class,0);
		}
		public Bool_termContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Bool_termContext(ParserRuleContext parent, int invokingState, String aTrue, String aFalse) {
			super(parent, invokingState);
			this.aTrue = aTrue;
			this.aFalse = aFalse;
		}
		@Override public int getRuleIndex() { return RULE_bool_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_term(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_term(this);
		}
	}

	public final Bool_termContext bool_term(String aTrue,String aFalse) throws RecognitionException {
		Bool_termContext _localctx = new Bool_termContext(_ctx, getState(), aTrue, aFalse);
		enterRule(_localctx, 28, RULE_bool_term);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(158);
			((Bool_termContext)_localctx).left = bool_factor(aTrue, aFalse);
			setState(159);
			((Bool_termContext)_localctx).rest = bool_term_chain(((Bool_termContext)_localctx).left.true_, ((Bool_termContext)_localctx).left.false_);

			        ((Bool_termContext)_localctx).true_ =  ((Bool_termContext)_localctx).rest.true_;
			        ((Bool_termContext)_localctx).false_ =  ((Bool_termContext)_localctx).rest.false_;
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_term_chainContext extends ParserRuleContext {
		public String aTrue;
		public String aFalse;
		public String true_;
		public String false_;
		public Bool_factorContext right;
		public Bool_term_chainContext rest;
		public TerminalNode AND() { return getToken(RoseParser.AND, 0); }
		public Bool_factorContext bool_factor() {
			return getRuleContext(Bool_factorContext.class,0);
		}
		public Bool_term_chainContext bool_term_chain() {
			return getRuleContext(Bool_term_chainContext.class,0);
		}
		public Bool_term_chainContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Bool_term_chainContext(ParserRuleContext parent, int invokingState, String aTrue, String aFalse) {
			super(parent, invokingState);
			this.aTrue = aTrue;
			this.aFalse = aFalse;
		}
		@Override public int getRuleIndex() { return RULE_bool_term_chain; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_term_chain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_term_chain(this);
		}
	}

	public final Bool_term_chainContext bool_term_chain(String aTrue,String aFalse) throws RecognitionException {
		Bool_term_chainContext _localctx = new Bool_term_chainContext(_ctx, getState(), aTrue, aFalse);
		enterRule(_localctx, 30, RULE_bool_term_chain);
		try {
			setState(169);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AND:
				enterOuterAlt(_localctx, 1);
				{
				setState(162);
				match(AND);

				        System.out.println(aTrue + ":");
				        ((Bool_term_chainContext)_localctx).true_ =  newLabel();
				      
				setState(164);
				((Bool_term_chainContext)_localctx).right = bool_factor(_localctx.true_, aFalse);
				setState(165);
				((Bool_term_chainContext)_localctx).rest = bool_term_chain(((Bool_term_chainContext)_localctx).right.true_, ((Bool_term_chainContext)_localctx).right.false_);

				        ((Bool_term_chainContext)_localctx).true_ =  ((Bool_term_chainContext)_localctx).rest.true_;
				        ((Bool_term_chainContext)_localctx).false_ =  ((Bool_term_chainContext)_localctx).rest.false_;
				      
				}
				break;
			case THEN:
			case OR:
				enterOuterAlt(_localctx, 2);
				{

				        ((Bool_term_chainContext)_localctx).true_ =  aTrue;
				        ((Bool_term_chainContext)_localctx).false_ =  aFalse;
				      
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_factorContext extends ParserRuleContext {
		public String aTrue;
		public String aFalse;
		public String true_;
		public String false_;
		public Bool_primaryContext b;
		public TerminalNode NOT() { return getToken(RoseParser.NOT, 0); }
		public Bool_primaryContext bool_primary() {
			return getRuleContext(Bool_primaryContext.class,0);
		}
		public Bool_factorContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Bool_factorContext(ParserRuleContext parent, int invokingState, String aTrue, String aFalse) {
			super(parent, invokingState);
			this.aTrue = aTrue;
			this.aFalse = aFalse;
		}
		@Override public int getRuleIndex() { return RULE_bool_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_factor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_factor(this);
		}
	}

	public final Bool_factorContext bool_factor(String aTrue,String aFalse) throws RecognitionException {
		Bool_factorContext _localctx = new Bool_factorContext(_ctx, getState(), aTrue, aFalse);
		enterRule(_localctx, 32, RULE_bool_factor);
		try {
			setState(178);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
				enterOuterAlt(_localctx, 1);
				{
				setState(171);
				match(NOT);
				setState(172);
				((Bool_factorContext)_localctx).b = bool_primary();

				        System.out.println(((Bool_factorContext)_localctx).b.code + aFalse);
				        System.out.println("\tb   \t" + aTrue);
				        ((Bool_factorContext)_localctx).true_ =  aTrue;
				        ((Bool_factorContext)_localctx).false_ =  aFalse;
				      
				}
				break;
			case ID:
			case CONST:
			case SUB:
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(175);
				((Bool_factorContext)_localctx).b = bool_primary();

				        System.out.println(((Bool_factorContext)_localctx).b.code + aTrue);
				        System.out.println("\tb   \t" + aFalse);
				        ((Bool_factorContext)_localctx).true_ =  aTrue;
				        ((Bool_factorContext)_localctx).false_ =  aFalse;
				      
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bool_primaryContext extends ParserRuleContext {
		public String code;
		public Arith_expressionContext left;
		public Relation_opContext op;
		public Arith_expressionContext right;
		public List<Arith_expressionContext> arith_expression() {
			return getRuleContexts(Arith_expressionContext.class);
		}
		public Arith_expressionContext arith_expression(int i) {
			return getRuleContext(Arith_expressionContext.class,i);
		}
		public Relation_opContext relation_op() {
			return getRuleContext(Relation_opContext.class,0);
		}
		public Bool_primaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bool_primary; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterBool_primary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitBool_primary(this);
		}
	}

	public final Bool_primaryContext bool_primary() throws RecognitionException {
		Bool_primaryContext _localctx = new Bool_primaryContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_bool_primary);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(180);
			((Bool_primaryContext)_localctx).left = arith_expression();
			setState(181);
			((Bool_primaryContext)_localctx).op = relation_op();
			setState(182);
			((Bool_primaryContext)_localctx).right = arith_expression();

			        ((Bool_primaryContext)_localctx).code =  ((Bool_primaryContext)_localctx).op.text + ((Bool_primaryContext)_localctx).left.reg + ", " + ((Bool_primaryContext)_localctx).right.reg + ", ";
			        releaseRegister();
			        releaseRegister();
			      
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Relation_opContext extends ParserRuleContext {
		public String text;
		public TerminalNode EQ() { return getToken(RoseParser.EQ, 0); }
		public TerminalNode NEQ() { return getToken(RoseParser.NEQ, 0); }
		public TerminalNode GT() { return getToken(RoseParser.GT, 0); }
		public TerminalNode GTE() { return getToken(RoseParser.GTE, 0); }
		public TerminalNode LT() { return getToken(RoseParser.LT, 0); }
		public TerminalNode LTE() { return getToken(RoseParser.LTE, 0); }
		public Relation_opContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_relation_op; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterRelation_op(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitRelation_op(this);
		}
	}

	public final Relation_opContext relation_op() throws RecognitionException {
		Relation_opContext _localctx = new Relation_opContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_relation_op);
		try {
			setState(197);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case EQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(185);
				match(EQ);
				 ((Relation_opContext)_localctx).text =  "\tbeq \t"; 
				}
				break;
			case NEQ:
				enterOuterAlt(_localctx, 2);
				{
				setState(187);
				match(NEQ);
				 ((Relation_opContext)_localctx).text =  "\tbne \t"; 
				}
				break;
			case GT:
				enterOuterAlt(_localctx, 3);
				{
				setState(189);
				match(GT);
				 ((Relation_opContext)_localctx).text =  "\tbgt \t"; 
				}
				break;
			case GTE:
				enterOuterAlt(_localctx, 4);
				{
				setState(191);
				match(GTE);
				 ((Relation_opContext)_localctx).text =  "\tbge \t"; 
				}
				break;
			case LT:
				enterOuterAlt(_localctx, 5);
				{
				setState(193);
				match(LT);
				 ((Relation_opContext)_localctx).text =  "\tblt \t"; 
				}
				break;
			case LTE:
				enterOuterAlt(_localctx, 6);
				{
				setState(195);
				match(LTE);
				 ((Relation_opContext)_localctx).text =  "\tble \t"; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_expressionContext extends ParserRuleContext {
		public String reg;
		public Arith_termContext left;
		public Arith_expr_chainContext arith_expr_chain;
		public Arith_expr_chainContext arith_expr_chain() {
			return getRuleContext(Arith_expr_chainContext.class,0);
		}
		public Arith_termContext arith_term() {
			return getRuleContext(Arith_termContext.class,0);
		}
		public Arith_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arith_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_expression(this);
		}
	}

	public final Arith_expressionContext arith_expression() throws RecognitionException {
		Arith_expressionContext _localctx = new Arith_expressionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_arith_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(199);
			((Arith_expressionContext)_localctx).left = arith_term();
			setState(200);
			((Arith_expressionContext)_localctx).arith_expr_chain = arith_expr_chain(((Arith_expressionContext)_localctx).left.reg);
			 ((Arith_expressionContext)_localctx).reg =  ((Arith_expressionContext)_localctx).arith_expr_chain.reg; 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_expr_chainContext extends ParserRuleContext {
		public String acc;
		public String reg;
		public Arith_termContext right;
		public Arith_expr_chainContext result;
		public TerminalNode ADD() { return getToken(RoseParser.ADD, 0); }
		public Arith_termContext arith_term() {
			return getRuleContext(Arith_termContext.class,0);
		}
		public Arith_expr_chainContext arith_expr_chain() {
			return getRuleContext(Arith_expr_chainContext.class,0);
		}
		public TerminalNode SUB() { return getToken(RoseParser.SUB, 0); }
		public Arith_expr_chainContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Arith_expr_chainContext(ParserRuleContext parent, int invokingState, String acc) {
			super(parent, invokingState);
			this.acc = acc;
		}
		@Override public int getRuleIndex() { return RULE_arith_expr_chain; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_expr_chain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_expr_chain(this);
		}
	}

	public final Arith_expr_chainContext arith_expr_chain(String acc) throws RecognitionException {
		Arith_expr_chainContext _localctx = new Arith_expr_chainContext(_ctx, getState(), acc);
		enterRule(_localctx, 40, RULE_arith_expr_chain);
		try {
			setState(216);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ADD:
				enterOuterAlt(_localctx, 1);
				{
				setState(203);
				match(ADD);
				setState(204);
				((Arith_expr_chainContext)_localctx).right = arith_term();

				        System.out.println("\tadd \t" + acc + ", " + acc + ", " + ((Arith_expr_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(206);
				((Arith_expr_chainContext)_localctx).result = arith_expr_chain(acc);

				        ((Arith_expr_chainContext)_localctx).reg =  ((Arith_expr_chainContext)_localctx).result.reg;
				      
				}
				break;
			case SUB:
				enterOuterAlt(_localctx, 2);
				{
				setState(209);
				match(SUB);
				setState(210);
				((Arith_expr_chainContext)_localctx).right = arith_term();

				        System.out.println("\tsub \t" + acc + ", " + acc + ", " + ((Arith_expr_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(212);
				((Arith_expr_chainContext)_localctx).result = arith_expr_chain(acc);

				        ((Arith_expr_chainContext)_localctx).reg =  ((Arith_expr_chainContext)_localctx).result.reg;
				      
				}
				break;
			case LOOP:
			case THEN:
			case DOTDOT:
			case SEMI:
			case EQ:
			case NEQ:
			case GT:
			case GTE:
			case LT:
			case LTE:
			case AND:
			case OR:
			case RPAREN:
				enterOuterAlt(_localctx, 3);
				{
				 ((Arith_expr_chainContext)_localctx).reg =  acc; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_termContext extends ParserRuleContext {
		public String reg;
		public Arith_factorContext left;
		public Arith_term_chainContext arith_term_chain;
		public Arith_term_chainContext arith_term_chain() {
			return getRuleContext(Arith_term_chainContext.class,0);
		}
		public Arith_factorContext arith_factor() {
			return getRuleContext(Arith_factorContext.class,0);
		}
		public Arith_termContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arith_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_term(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_term(this);
		}
	}

	public final Arith_termContext arith_term() throws RecognitionException {
		Arith_termContext _localctx = new Arith_termContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_arith_term);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			((Arith_termContext)_localctx).left = arith_factor();
			setState(219);
			((Arith_termContext)_localctx).arith_term_chain = arith_term_chain(((Arith_termContext)_localctx).left.reg);
			 ((Arith_termContext)_localctx).reg =  ((Arith_termContext)_localctx).arith_term_chain.reg; 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_term_chainContext extends ParserRuleContext {
		public String acc;
		public String reg;
		public Arith_factorContext right;
		public Arith_term_chainContext result;
		public TerminalNode MUL() { return getToken(RoseParser.MUL, 0); }
		public Arith_factorContext arith_factor() {
			return getRuleContext(Arith_factorContext.class,0);
		}
		public Arith_term_chainContext arith_term_chain() {
			return getRuleContext(Arith_term_chainContext.class,0);
		}
		public TerminalNode DIV() { return getToken(RoseParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(RoseParser.MOD, 0); }
		public Arith_term_chainContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Arith_term_chainContext(ParserRuleContext parent, int invokingState, String acc) {
			super(parent, invokingState);
			this.acc = acc;
		}
		@Override public int getRuleIndex() { return RULE_arith_term_chain; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_term_chain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_term_chain(this);
		}
	}

	public final Arith_term_chainContext arith_term_chain(String acc) throws RecognitionException {
		Arith_term_chainContext _localctx = new Arith_term_chainContext(_ctx, getState(), acc);
		enterRule(_localctx, 44, RULE_arith_term_chain);
		try {
			setState(241);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MUL:
				enterOuterAlt(_localctx, 1);
				{
				setState(222);
				match(MUL);
				setState(223);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\tmul \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(225);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case DIV:
				enterOuterAlt(_localctx, 2);
				{
				setState(228);
				match(DIV);
				setState(229);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\tdiv \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(231);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case MOD:
				enterOuterAlt(_localctx, 3);
				{
				setState(234);
				match(MOD);
				setState(235);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\trem \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(237);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case LOOP:
			case THEN:
			case DOTDOT:
			case SEMI:
			case ADD:
			case SUB:
			case EQ:
			case NEQ:
			case GT:
			case GTE:
			case LT:
			case LTE:
			case AND:
			case OR:
			case RPAREN:
				enterOuterAlt(_localctx, 4);
				{
				 ((Arith_term_chainContext)_localctx).reg =  acc; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_factorContext extends ParserRuleContext {
		public String reg;
		public Arith_primaryContext prim;
		public TerminalNode SUB() { return getToken(RoseParser.SUB, 0); }
		public Arith_primaryContext arith_primary() {
			return getRuleContext(Arith_primaryContext.class,0);
		}
		public Arith_factorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arith_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_factor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_factor(this);
		}
	}

	public final Arith_factorContext arith_factor() throws RecognitionException {
		Arith_factorContext _localctx = new Arith_factorContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_arith_factor);
		try {
			setState(250);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SUB:
				enterOuterAlt(_localctx, 1);
				{
				setState(243);
				match(SUB);
				setState(244);
				((Arith_factorContext)_localctx).prim = arith_primary();

				        System.out.println("\tneg \t" + ((Arith_factorContext)_localctx).prim.reg + ", " + ((Arith_factorContext)_localctx).prim.reg);
				        ((Arith_factorContext)_localctx).reg =  ((Arith_factorContext)_localctx).prim.reg;
				      
				}
				break;
			case ID:
			case CONST:
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(247);
				((Arith_factorContext)_localctx).prim = arith_primary();
				 ((Arith_factorContext)_localctx).reg =  ((Arith_factorContext)_localctx).prim.reg; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Arith_primaryContext extends ParserRuleContext {
		public String reg;
		public Token CONST;
		public Token ID;
		public Arith_expressionContext e;
		public TerminalNode CONST() { return getToken(RoseParser.CONST, 0); }
		public TerminalNode ID() { return getToken(RoseParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(RoseParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(RoseParser.RPAREN, 0); }
		public Arith_expressionContext arith_expression() {
			return getRuleContext(Arith_expressionContext.class,0);
		}
		public Arith_primaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arith_primary; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).enterArith_primary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof RoseListener ) ((RoseListener)listener).exitArith_primary(this);
		}
	}

	public final Arith_primaryContext arith_primary() throws RecognitionException {
		Arith_primaryContext _localctx = new Arith_primaryContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_arith_primary);
		try {
			setState(261);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
				enterOuterAlt(_localctx, 1);
				{
				setState(252);
				((Arith_primaryContext)_localctx).CONST = match(CONST);

				        String r = allocateRegister();
				        System.out.println("\tli  \t" + r + ", " + (((Arith_primaryContext)_localctx).CONST!=null?((Arith_primaryContext)_localctx).CONST.getText():null));
				        ((Arith_primaryContext)_localctx).reg =  r;
				      
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(254);
				((Arith_primaryContext)_localctx).ID = match(ID);

				        String r = allocateRegister();
				        System.out.println("\tla  \t" + r + ", " + (((Arith_primaryContext)_localctx).ID!=null?((Arith_primaryContext)_localctx).ID.getText():null));
				        System.out.println("\tlw  \t" + r + ", 0(" + r + ")");
				        ((Arith_primaryContext)_localctx).reg =  r;
				      
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 3);
				{
				setState(256);
				match(LPAREN);
				setState(257);
				((Arith_primaryContext)_localctx).e = arith_expression();
				setState(258);
				match(RPAREN);
				 ((Arith_primaryContext)_localctx).reg =  ((Arith_primaryContext)_localctx).e.reg; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\'\u0108\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001B\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003N\b\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004"+
		"V\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u0080\b\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u009d\b\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00aa\b\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u00b3\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0003\u0012\u00c6\b\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u00d9\b\u0014\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u00f2\b\u0016"+
		"\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0003\u0017\u00fb\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0003\u0018\u0106\b\u0018\u0001\u0018\u0000\u0000\u0019\u0000\u0002\u0004"+
		"\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \""+
		"$&(*,.0\u0000\u0000\u0106\u00002\u0001\u0000\u0000\u0000\u0002A\u0001"+
		"\u0000\u0000\u0000\u0004C\u0001\u0000\u0000\u0000\u0006M\u0001\u0000\u0000"+
		"\u0000\bU\u0001\u0000\u0000\u0000\nW\u0001\u0000\u0000\u0000\f]\u0001"+
		"\u0000\u0000\u0000\u000eb\u0001\u0000\u0000\u0000\u0010g\u0001\u0000\u0000"+
		"\u0000\u0012k\u0001\u0000\u0000\u0000\u0014\u007f\u0001\u0000\u0000\u0000"+
		"\u0016\u0081\u0001\u0000\u0000\u0000\u0018\u0090\u0001\u0000\u0000\u0000"+
		"\u001a\u009c\u0001\u0000\u0000\u0000\u001c\u009e\u0001\u0000\u0000\u0000"+
		"\u001e\u00a9\u0001\u0000\u0000\u0000 \u00b2\u0001\u0000\u0000\u0000\""+
		"\u00b4\u0001\u0000\u0000\u0000$\u00c5\u0001\u0000\u0000\u0000&\u00c7\u0001"+
		"\u0000\u0000\u0000(\u00d8\u0001\u0000\u0000\u0000*\u00da\u0001\u0000\u0000"+
		"\u0000,\u00f1\u0001\u0000\u0000\u0000.\u00fa\u0001\u0000\u0000\u00000"+
		"\u0105\u0001\u0000\u0000\u000023\u0005\f\u0000\u000034\u0005\n\u0000\u0000"+
		"45\u0006\u0000\uffff\uffff\u000056\u0005\u0002\u0000\u000067\u0003\u0002"+
		"\u0001\u000078\u0006\u0000\uffff\uffff\u000089\u0005\u0001\u0000\u0000"+
		"9:\u0003\u0006\u0003\u0000:;\u0005\u0004\u0000\u0000;<\u0005\u0014\u0000"+
		"\u0000<\u0001\u0001\u0000\u0000\u0000=>\u0003\u0004\u0002\u0000>?\u0003"+
		"\u0002\u0001\u0000?B\u0001\u0000\u0000\u0000@B\u0001\u0000\u0000\u0000"+
		"A=\u0001\u0000\u0000\u0000A@\u0001\u0000\u0000\u0000B\u0003\u0001\u0000"+
		"\u0000\u0000CD\u0005\u0010\u0000\u0000DE\u0005\u0012\u0000\u0000EF\u0005"+
		"\t\u0000\u0000FG\u0005\u0014\u0000\u0000GH\u0006\u0002\uffff\uffff\u0000"+
		"H\u0005\u0001\u0000\u0000\u0000IJ\u0003\b\u0004\u0000JK\u0003\u0006\u0003"+
		"\u0000KN\u0001\u0000\u0000\u0000LN\u0001\u0000\u0000\u0000MI\u0001\u0000"+
		"\u0000\u0000ML\u0001\u0000\u0000\u0000N\u0007\u0001\u0000\u0000\u0000"+
		"OV\u0003\n\u0005\u0000PV\u0003\u0012\t\u0000QV\u0003\u0016\u000b\u0000"+
		"RV\u0003\u0010\b\u0000SV\u0003\f\u0006\u0000TV\u0003\u000e\u0007\u0000"+
		"UO\u0001\u0000\u0000\u0000UP\u0001\u0000\u0000\u0000UQ\u0001\u0000\u0000"+
		"\u0000UR\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UT\u0001\u0000"+
		"\u0000\u0000V\t\u0001\u0000\u0000\u0000WX\u0005\u0010\u0000\u0000XY\u0005"+
		"#\u0000\u0000YZ\u0003&\u0013\u0000Z[\u0005\u0014\u0000\u0000[\\\u0006"+
		"\u0005\uffff\uffff\u0000\\\u000b\u0001\u0000\u0000\u0000]^\u0005\r\u0000"+
		"\u0000^_\u0005\u0010\u0000\u0000_`\u0005\u0014\u0000\u0000`a\u0006\u0006"+
		"\uffff\uffff\u0000a\r\u0001\u0000\u0000\u0000bc\u0005\u000f\u0000\u0000"+
		"cd\u0003&\u0013\u0000de\u0005\u0014\u0000\u0000ef\u0006\u0007\uffff\uffff"+
		"\u0000f\u000f\u0001\u0000\u0000\u0000gh\u0005\u0005\u0000\u0000hi\u0005"+
		"\u0014\u0000\u0000ij\u0006\b\uffff\uffff\u0000j\u0011\u0001\u0000\u0000"+
		"\u0000kl\u0005\u0007\u0000\u0000lm\u0006\t\uffff\uffff\u0000mn\u0003\u0018"+
		"\f\u0000no\u0005\u000e\u0000\u0000op\u0006\t\uffff\uffff\u0000pq\u0003"+
		"\u0006\u0003\u0000qr\u0006\t\uffff\uffff\u0000rs\u0003\u0014\n\u0000s"+
		"t\u0005\u0014\u0000\u0000t\u0013\u0001\u0000\u0000\u0000uv\u0005\u0004"+
		"\u0000\u0000vw\u0005\u0007\u0000\u0000w\u0080\u0006\n\uffff\uffff\u0000"+
		"xy\u0005\u0003\u0000\u0000yz\u0006\n\uffff\uffff\u0000z{\u0003\u0006\u0003"+
		"\u0000{|\u0005\u0004\u0000\u0000|}\u0005\u0007\u0000\u0000}~\u0006\n\uffff"+
		"\uffff\u0000~\u0080\u0001\u0000\u0000\u0000\u007fu\u0001\u0000\u0000\u0000"+
		"\u007fx\u0001\u0000\u0000\u0000\u0080\u0015\u0001\u0000\u0000\u0000\u0081"+
		"\u0082\u0005\u0006\u0000\u0000\u0082\u0083\u0005\u0010\u0000\u0000\u0083"+
		"\u0084\u0005\b\u0000\u0000\u0084\u0085\u0003&\u0013\u0000\u0085\u0086"+
		"\u0006\u000b\uffff\uffff\u0000\u0086\u0087\u0005\u0013\u0000\u0000\u0087"+
		"\u0088\u0003&\u0013\u0000\u0088\u0089\u0005\u000b\u0000\u0000\u0089\u008a"+
		"\u0006\u000b\uffff\uffff\u0000\u008a\u008b\u0003\u0006\u0003\u0000\u008b"+
		"\u008c\u0005\u0004\u0000\u0000\u008c\u008d\u0005\u0006\u0000\u0000\u008d"+
		"\u008e\u0005\u0014\u0000\u0000\u008e\u008f\u0006\u000b\uffff\uffff\u0000"+
		"\u008f\u0017\u0001\u0000\u0000\u0000\u0090\u0091\u0006\f\uffff\uffff\u0000"+
		"\u0091\u0092\u0003\u001c\u000e\u0000\u0092\u0093\u0003\u001a\r\u0000\u0093"+
		"\u0094\u0006\f\uffff\uffff\u0000\u0094\u0019\u0001\u0000\u0000\u0000\u0095"+
		"\u0096\u0005!\u0000\u0000\u0096\u0097\u0006\r\uffff\uffff\u0000\u0097"+
		"\u0098\u0003\u001c\u000e\u0000\u0098\u0099\u0003\u001a\r\u0000\u0099\u009a"+
		"\u0006\r\uffff\uffff\u0000\u009a\u009d\u0001\u0000\u0000\u0000\u009b\u009d"+
		"\u0006\r\uffff\uffff\u0000\u009c\u0095\u0001\u0000\u0000\u0000\u009c\u009b"+
		"\u0001\u0000\u0000\u0000\u009d\u001b\u0001\u0000\u0000\u0000\u009e\u009f"+
		"\u0003 \u0010\u0000\u009f\u00a0\u0003\u001e\u000f\u0000\u00a0\u00a1\u0006"+
		"\u000e\uffff\uffff\u0000\u00a1\u001d\u0001\u0000\u0000\u0000\u00a2\u00a3"+
		"\u0005 \u0000\u0000\u00a3\u00a4\u0006\u000f\uffff\uffff\u0000\u00a4\u00a5"+
		"\u0003 \u0010\u0000\u00a5\u00a6\u0003\u001e\u000f\u0000\u00a6\u00a7\u0006"+
		"\u000f\uffff\uffff\u0000\u00a7\u00aa\u0001\u0000\u0000\u0000\u00a8\u00aa"+
		"\u0006\u000f\uffff\uffff\u0000\u00a9\u00a2\u0001\u0000\u0000\u0000\u00a9"+
		"\u00a8\u0001\u0000\u0000\u0000\u00aa\u001f\u0001\u0000\u0000\u0000\u00ab"+
		"\u00ac\u0005\"\u0000\u0000\u00ac\u00ad\u0003\"\u0011\u0000\u00ad\u00ae"+
		"\u0006\u0010\uffff\uffff\u0000\u00ae\u00b3\u0001\u0000\u0000\u0000\u00af"+
		"\u00b0\u0003\"\u0011\u0000\u00b0\u00b1\u0006\u0010\uffff\uffff\u0000\u00b1"+
		"\u00b3\u0001\u0000\u0000\u0000\u00b2\u00ab\u0001\u0000\u0000\u0000\u00b2"+
		"\u00af\u0001\u0000\u0000\u0000\u00b3!\u0001\u0000\u0000\u0000\u00b4\u00b5"+
		"\u0003&\u0013\u0000\u00b5\u00b6\u0003$\u0012\u0000\u00b6\u00b7\u0003&"+
		"\u0013\u0000\u00b7\u00b8\u0006\u0011\uffff\uffff\u0000\u00b8#\u0001\u0000"+
		"\u0000\u0000\u00b9\u00ba\u0005\u001a\u0000\u0000\u00ba\u00c6\u0006\u0012"+
		"\uffff\uffff\u0000\u00bb\u00bc\u0005\u001b\u0000\u0000\u00bc\u00c6\u0006"+
		"\u0012\uffff\uffff\u0000\u00bd\u00be\u0005\u001c\u0000\u0000\u00be\u00c6"+
		"\u0006\u0012\uffff\uffff\u0000\u00bf\u00c0\u0005\u001d\u0000\u0000\u00c0"+
		"\u00c6\u0006\u0012\uffff\uffff\u0000\u00c1\u00c2\u0005\u001e\u0000\u0000"+
		"\u00c2\u00c6\u0006\u0012\uffff\uffff\u0000\u00c3\u00c4\u0005\u001f\u0000"+
		"\u0000\u00c4\u00c6\u0006\u0012\uffff\uffff\u0000\u00c5\u00b9\u0001\u0000"+
		"\u0000\u0000\u00c5\u00bb\u0001\u0000\u0000\u0000\u00c5\u00bd\u0001\u0000"+
		"\u0000\u0000\u00c5\u00bf\u0001\u0000\u0000\u0000\u00c5\u00c1\u0001\u0000"+
		"\u0000\u0000\u00c5\u00c3\u0001\u0000\u0000\u0000\u00c6%\u0001\u0000\u0000"+
		"\u0000\u00c7\u00c8\u0003*\u0015\u0000\u00c8\u00c9\u0003(\u0014\u0000\u00c9"+
		"\u00ca\u0006\u0013\uffff\uffff\u0000\u00ca\'\u0001\u0000\u0000\u0000\u00cb"+
		"\u00cc\u0005\u0015\u0000\u0000\u00cc\u00cd\u0003*\u0015\u0000\u00cd\u00ce"+
		"\u0006\u0014\uffff\uffff\u0000\u00ce\u00cf\u0003(\u0014\u0000\u00cf\u00d0"+
		"\u0006\u0014\uffff\uffff\u0000\u00d0\u00d9\u0001\u0000\u0000\u0000\u00d1"+
		"\u00d2\u0005\u0016\u0000\u0000\u00d2\u00d3\u0003*\u0015\u0000\u00d3\u00d4"+
		"\u0006\u0014\uffff\uffff\u0000\u00d4\u00d5\u0003(\u0014\u0000\u00d5\u00d6"+
		"\u0006\u0014\uffff\uffff\u0000\u00d6\u00d9\u0001\u0000\u0000\u0000\u00d7"+
		"\u00d9\u0006\u0014\uffff\uffff\u0000\u00d8\u00cb\u0001\u0000\u0000\u0000"+
		"\u00d8\u00d1\u0001\u0000\u0000\u0000\u00d8\u00d7\u0001\u0000\u0000\u0000"+
		"\u00d9)\u0001\u0000\u0000\u0000\u00da\u00db\u0003.\u0017\u0000\u00db\u00dc"+
		"\u0003,\u0016\u0000\u00dc\u00dd\u0006\u0015\uffff\uffff\u0000\u00dd+\u0001"+
		"\u0000\u0000\u0000\u00de\u00df\u0005\u0017\u0000\u0000\u00df\u00e0\u0003"+
		".\u0017\u0000\u00e0\u00e1\u0006\u0016\uffff\uffff\u0000\u00e1\u00e2\u0003"+
		",\u0016\u0000\u00e2\u00e3\u0006\u0016\uffff\uffff\u0000\u00e3\u00f2\u0001"+
		"\u0000\u0000\u0000\u00e4\u00e5\u0005\u0018\u0000\u0000\u00e5\u00e6\u0003"+
		".\u0017\u0000\u00e6\u00e7\u0006\u0016\uffff\uffff\u0000\u00e7\u00e8\u0003"+
		",\u0016\u0000\u00e8\u00e9\u0006\u0016\uffff\uffff\u0000\u00e9\u00f2\u0001"+
		"\u0000\u0000\u0000\u00ea\u00eb\u0005\u0019\u0000\u0000\u00eb\u00ec\u0003"+
		".\u0017\u0000\u00ec\u00ed\u0006\u0016\uffff\uffff\u0000\u00ed\u00ee\u0003"+
		",\u0016\u0000\u00ee\u00ef\u0006\u0016\uffff\uffff\u0000\u00ef\u00f2\u0001"+
		"\u0000\u0000\u0000\u00f0\u00f2\u0006\u0016\uffff\uffff\u0000\u00f1\u00de"+
		"\u0001\u0000\u0000\u0000\u00f1\u00e4\u0001\u0000\u0000\u0000\u00f1\u00ea"+
		"\u0001\u0000\u0000\u0000\u00f1\u00f0\u0001\u0000\u0000\u0000\u00f2-\u0001"+
		"\u0000\u0000\u0000\u00f3\u00f4\u0005\u0016\u0000\u0000\u00f4\u00f5\u0003"+
		"0\u0018\u0000\u00f5\u00f6\u0006\u0017\uffff\uffff\u0000\u00f6\u00fb\u0001"+
		"\u0000\u0000\u0000\u00f7\u00f8\u00030\u0018\u0000\u00f8\u00f9\u0006\u0017"+
		"\uffff\uffff\u0000\u00f9\u00fb\u0001\u0000\u0000\u0000\u00fa\u00f3\u0001"+
		"\u0000\u0000\u0000\u00fa\u00f7\u0001\u0000\u0000\u0000\u00fb/\u0001\u0000"+
		"\u0000\u0000\u00fc\u00fd\u0005\u0011\u0000\u0000\u00fd\u0106\u0006\u0018"+
		"\uffff\uffff\u0000\u00fe\u00ff\u0005\u0010\u0000\u0000\u00ff\u0106\u0006"+
		"\u0018\uffff\uffff\u0000\u0100\u0101\u0005$\u0000\u0000\u0101\u0102\u0003"+
		"&\u0013\u0000\u0102\u0103\u0005%\u0000\u0000\u0103\u0104\u0006\u0018\uffff"+
		"\uffff\u0000\u0104\u0106\u0001\u0000\u0000\u0000\u0105\u00fc\u0001\u0000"+
		"\u0000\u0000\u0105\u00fe\u0001\u0000\u0000\u0000\u0105\u0100\u0001\u0000"+
		"\u0000\u0000\u01061\u0001\u0000\u0000\u0000\fAMU\u007f\u009c\u00a9\u00b2"+
		"\u00c5\u00d8\u00f1\u00fa\u0105";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}