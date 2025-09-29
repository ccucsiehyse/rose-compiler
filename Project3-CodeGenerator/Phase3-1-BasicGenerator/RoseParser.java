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
		RULE_write_statement = 7, RULE_exit_statement = 8, RULE_arith_expression = 9, 
		RULE_arith_expr_chain = 10, RULE_arith_term = 11, RULE_arith_term_chain = 12, 
		RULE_arith_factor = 13, RULE_arith_primary = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variables", "variable", "statements", "statement", "assignment_statement", 
			"read_statement", "write_statement", "exit_statement", "arith_expression", 
			"arith_expr_chain", "arith_term", "arith_term_chain", "arith_factor", 
			"arith_primary"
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


	    java.util.Map<String, String> symbolTable = new java.util.HashMap<>();
	    int regCount = 0;
	    String allocateRegister() {
	        if (regCount >= 10) throw new RuntimeException("Out of registers");
	        return "$t" + (regCount++);
	    }
	    void releaseRegister() {
	        if (regCount > 0) regCount--;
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
			setState(30);
			match(PROCEDURE);
			setState(31);
			match(IS);

			        System.out.println("\t.data");
			      
			setState(33);
			match(DECLARE);
			setState(34);
			variables();

			        System.out.println("\n\t.text\nmain:");
			      
			setState(36);
			match(BEGIN);
			setState(37);
			statements();
			setState(38);
			match(END);
			setState(39);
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
			setState(45);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(41);
				variable();
				setState(42);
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
			setState(47);
			((VariableContext)_localctx).ID = match(ID);
			setState(48);
			match(COLON);
			setState(49);
			match(INTEGER);
			setState(50);
			match(SEMI);

			        symbolTable.put((((VariableContext)_localctx).ID!=null?((VariableContext)_localctx).ID.getText():null), (((VariableContext)_localctx).ID!=null?((VariableContext)_localctx).ID.getText():null));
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
			setState(57);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case EXIT:
			case READ:
			case WRITE:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(53);
				statement();
				setState(54);
				statements();
				}
				break;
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
			setState(63);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(59);
				assignment_statement();
				}
				break;
			case EXIT:
				enterOuterAlt(_localctx, 2);
				{
				setState(60);
				exit_statement();
				}
				break;
			case READ:
				enterOuterAlt(_localctx, 3);
				{
				setState(61);
				read_statement();
				}
				break;
			case WRITE:
				enterOuterAlt(_localctx, 4);
				{
				setState(62);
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
			setState(65);
			((Assignment_statementContext)_localctx).ID = match(ID);
			setState(66);
			match(ASSIGN);
			setState(67);
			((Assignment_statementContext)_localctx).arith_expression = arith_expression();
			setState(68);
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
			setState(71);
			match(READ);
			setState(72);
			((Read_statementContext)_localctx).ID = match(ID);
			setState(73);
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
			setState(76);
			match(WRITE);
			setState(77);
			((Write_statementContext)_localctx).arith_expression = arith_expression();
			setState(78);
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
			setState(81);
			match(EXIT);
			setState(82);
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
		enterRule(_localctx, 18, RULE_arith_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			((Arith_expressionContext)_localctx).left = arith_term();
			setState(86);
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
		enterRule(_localctx, 20, RULE_arith_expr_chain);
		try {
			setState(102);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ADD:
				enterOuterAlt(_localctx, 1);
				{
				setState(89);
				match(ADD);
				setState(90);
				((Arith_expr_chainContext)_localctx).right = arith_term();

				        System.out.println("\tadd \t" + acc + ", " + acc + ", " + ((Arith_expr_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(92);
				((Arith_expr_chainContext)_localctx).result = arith_expr_chain(acc);

				        ((Arith_expr_chainContext)_localctx).reg =  ((Arith_expr_chainContext)_localctx).result.reg;
				      
				}
				break;
			case SUB:
				enterOuterAlt(_localctx, 2);
				{
				setState(95);
				match(SUB);
				setState(96);
				((Arith_expr_chainContext)_localctx).right = arith_term();

				        System.out.println("\tsub \t" + acc + ", " + acc + ", " + ((Arith_expr_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(98);
				((Arith_expr_chainContext)_localctx).result = arith_expr_chain(acc);

				        ((Arith_expr_chainContext)_localctx).reg =  ((Arith_expr_chainContext)_localctx).result.reg;
				      
				}
				break;
			case SEMI:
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
		enterRule(_localctx, 22, RULE_arith_term);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(104);
			((Arith_termContext)_localctx).left = arith_factor();
			setState(105);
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
		enterRule(_localctx, 24, RULE_arith_term_chain);
		try {
			setState(127);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MUL:
				enterOuterAlt(_localctx, 1);
				{
				setState(108);
				match(MUL);
				setState(109);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\tmul \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(111);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case DIV:
				enterOuterAlt(_localctx, 2);
				{
				setState(114);
				match(DIV);
				setState(115);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\tdiv \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(117);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case MOD:
				enterOuterAlt(_localctx, 3);
				{
				setState(120);
				match(MOD);
				setState(121);
				((Arith_term_chainContext)_localctx).right = arith_factor();

				        System.out.println("\trem \t" + acc + ", " + acc + ", " + ((Arith_term_chainContext)_localctx).right.reg);
				        releaseRegister();
				      
				setState(123);
				((Arith_term_chainContext)_localctx).result = arith_term_chain(acc);

				        ((Arith_term_chainContext)_localctx).reg =  ((Arith_term_chainContext)_localctx).result.reg;
				      
				}
				break;
			case SEMI:
			case ADD:
			case SUB:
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
		enterRule(_localctx, 26, RULE_arith_factor);
		try {
			setState(136);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SUB:
				enterOuterAlt(_localctx, 1);
				{
				setState(129);
				match(SUB);
				setState(130);
				((Arith_factorContext)_localctx).prim = arith_primary();

				        String r = allocateRegister();
				        System.out.println("\tli  \t" + r + ", 0");
				        System.out.println("\tsub \t" + ((Arith_factorContext)_localctx).prim.reg + ", " + r + ", " + ((Arith_factorContext)_localctx).prim.reg);
				        releaseRegister();
				        ((Arith_factorContext)_localctx).reg =  ((Arith_factorContext)_localctx).prim.reg;
				      
				}
				break;
			case ID:
			case CONST:
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(133);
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
		enterRule(_localctx, 28, RULE_arith_primary);
		try {
			setState(147);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
				enterOuterAlt(_localctx, 1);
				{
				setState(138);
				((Arith_primaryContext)_localctx).CONST = match(CONST);

				        String r = allocateRegister();
				        System.out.println("\tli  \t" + r + ", " + (((Arith_primaryContext)_localctx).CONST!=null?((Arith_primaryContext)_localctx).CONST.getText():null));
				        ((Arith_primaryContext)_localctx).reg =  r;
				      
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(140);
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
				setState(142);
				match(LPAREN);
				setState(143);
				((Arith_primaryContext)_localctx).e = arith_expression();
				setState(144);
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
		"\u0004\u0001\'\u0096\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u0001.\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0003\u0003:\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004@\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\ng\b\n\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0080\b\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u0089\b\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0003\u000e\u0094\b\u000e\u0001\u000e\u0000\u0000\u000f"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u0000\u0000\u0093\u0000\u001e\u0001\u0000\u0000\u0000\u0002-\u0001"+
		"\u0000\u0000\u0000\u0004/\u0001\u0000\u0000\u0000\u00069\u0001\u0000\u0000"+
		"\u0000\b?\u0001\u0000\u0000\u0000\nA\u0001\u0000\u0000\u0000\fG\u0001"+
		"\u0000\u0000\u0000\u000eL\u0001\u0000\u0000\u0000\u0010Q\u0001\u0000\u0000"+
		"\u0000\u0012U\u0001\u0000\u0000\u0000\u0014f\u0001\u0000\u0000\u0000\u0016"+
		"h\u0001\u0000\u0000\u0000\u0018\u007f\u0001\u0000\u0000\u0000\u001a\u0088"+
		"\u0001\u0000\u0000\u0000\u001c\u0093\u0001\u0000\u0000\u0000\u001e\u001f"+
		"\u0005\f\u0000\u0000\u001f \u0005\n\u0000\u0000 !\u0006\u0000\uffff\uffff"+
		"\u0000!\"\u0005\u0002\u0000\u0000\"#\u0003\u0002\u0001\u0000#$\u0006\u0000"+
		"\uffff\uffff\u0000$%\u0005\u0001\u0000\u0000%&\u0003\u0006\u0003\u0000"+
		"&\'\u0005\u0004\u0000\u0000\'(\u0005\u0014\u0000\u0000(\u0001\u0001\u0000"+
		"\u0000\u0000)*\u0003\u0004\u0002\u0000*+\u0003\u0002\u0001\u0000+.\u0001"+
		"\u0000\u0000\u0000,.\u0001\u0000\u0000\u0000-)\u0001\u0000\u0000\u0000"+
		"-,\u0001\u0000\u0000\u0000.\u0003\u0001\u0000\u0000\u0000/0\u0005\u0010"+
		"\u0000\u000001\u0005\u0012\u0000\u000012\u0005\t\u0000\u000023\u0005\u0014"+
		"\u0000\u000034\u0006\u0002\uffff\uffff\u00004\u0005\u0001\u0000\u0000"+
		"\u000056\u0003\b\u0004\u000067\u0003\u0006\u0003\u00007:\u0001\u0000\u0000"+
		"\u00008:\u0001\u0000\u0000\u000095\u0001\u0000\u0000\u000098\u0001\u0000"+
		"\u0000\u0000:\u0007\u0001\u0000\u0000\u0000;@\u0003\n\u0005\u0000<@\u0003"+
		"\u0010\b\u0000=@\u0003\f\u0006\u0000>@\u0003\u000e\u0007\u0000?;\u0001"+
		"\u0000\u0000\u0000?<\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000\u0000"+
		"?>\u0001\u0000\u0000\u0000@\t\u0001\u0000\u0000\u0000AB\u0005\u0010\u0000"+
		"\u0000BC\u0005#\u0000\u0000CD\u0003\u0012\t\u0000DE\u0005\u0014\u0000"+
		"\u0000EF\u0006\u0005\uffff\uffff\u0000F\u000b\u0001\u0000\u0000\u0000"+
		"GH\u0005\r\u0000\u0000HI\u0005\u0010\u0000\u0000IJ\u0005\u0014\u0000\u0000"+
		"JK\u0006\u0006\uffff\uffff\u0000K\r\u0001\u0000\u0000\u0000LM\u0005\u000f"+
		"\u0000\u0000MN\u0003\u0012\t\u0000NO\u0005\u0014\u0000\u0000OP\u0006\u0007"+
		"\uffff\uffff\u0000P\u000f\u0001\u0000\u0000\u0000QR\u0005\u0005\u0000"+
		"\u0000RS\u0005\u0014\u0000\u0000ST\u0006\b\uffff\uffff\u0000T\u0011\u0001"+
		"\u0000\u0000\u0000UV\u0003\u0016\u000b\u0000VW\u0003\u0014\n\u0000WX\u0006"+
		"\t\uffff\uffff\u0000X\u0013\u0001\u0000\u0000\u0000YZ\u0005\u0015\u0000"+
		"\u0000Z[\u0003\u0016\u000b\u0000[\\\u0006\n\uffff\uffff\u0000\\]\u0003"+
		"\u0014\n\u0000]^\u0006\n\uffff\uffff\u0000^g\u0001\u0000\u0000\u0000_"+
		"`\u0005\u0016\u0000\u0000`a\u0003\u0016\u000b\u0000ab\u0006\n\uffff\uffff"+
		"\u0000bc\u0003\u0014\n\u0000cd\u0006\n\uffff\uffff\u0000dg\u0001\u0000"+
		"\u0000\u0000eg\u0006\n\uffff\uffff\u0000fY\u0001\u0000\u0000\u0000f_\u0001"+
		"\u0000\u0000\u0000fe\u0001\u0000\u0000\u0000g\u0015\u0001\u0000\u0000"+
		"\u0000hi\u0003\u001a\r\u0000ij\u0003\u0018\f\u0000jk\u0006\u000b\uffff"+
		"\uffff\u0000k\u0017\u0001\u0000\u0000\u0000lm\u0005\u0017\u0000\u0000"+
		"mn\u0003\u001a\r\u0000no\u0006\f\uffff\uffff\u0000op\u0003\u0018\f\u0000"+
		"pq\u0006\f\uffff\uffff\u0000q\u0080\u0001\u0000\u0000\u0000rs\u0005\u0018"+
		"\u0000\u0000st\u0003\u001a\r\u0000tu\u0006\f\uffff\uffff\u0000uv\u0003"+
		"\u0018\f\u0000vw\u0006\f\uffff\uffff\u0000w\u0080\u0001\u0000\u0000\u0000"+
		"xy\u0005\u0019\u0000\u0000yz\u0003\u001a\r\u0000z{\u0006\f\uffff\uffff"+
		"\u0000{|\u0003\u0018\f\u0000|}\u0006\f\uffff\uffff\u0000}\u0080\u0001"+
		"\u0000\u0000\u0000~\u0080\u0006\f\uffff\uffff\u0000\u007fl\u0001\u0000"+
		"\u0000\u0000\u007fr\u0001\u0000\u0000\u0000\u007fx\u0001\u0000\u0000\u0000"+
		"\u007f~\u0001\u0000\u0000\u0000\u0080\u0019\u0001\u0000\u0000\u0000\u0081"+
		"\u0082\u0005\u0016\u0000\u0000\u0082\u0083\u0003\u001c\u000e\u0000\u0083"+
		"\u0084\u0006\r\uffff\uffff\u0000\u0084\u0089\u0001\u0000\u0000\u0000\u0085"+
		"\u0086\u0003\u001c\u000e\u0000\u0086\u0087\u0006\r\uffff\uffff\u0000\u0087"+
		"\u0089\u0001\u0000\u0000\u0000\u0088\u0081\u0001\u0000\u0000\u0000\u0088"+
		"\u0085\u0001\u0000\u0000\u0000\u0089\u001b\u0001\u0000\u0000\u0000\u008a"+
		"\u008b\u0005\u0011\u0000\u0000\u008b\u0094\u0006\u000e\uffff\uffff\u0000"+
		"\u008c\u008d\u0005\u0010\u0000\u0000\u008d\u0094\u0006\u000e\uffff\uffff"+
		"\u0000\u008e\u008f\u0005$\u0000\u0000\u008f\u0090\u0003\u0012\t\u0000"+
		"\u0090\u0091\u0005%\u0000\u0000\u0091\u0092\u0006\u000e\uffff\uffff\u0000"+
		"\u0092\u0094\u0001\u0000\u0000\u0000\u0093\u008a\u0001\u0000\u0000\u0000"+
		"\u0093\u008c\u0001\u0000\u0000\u0000\u0093\u008e\u0001\u0000\u0000\u0000"+
		"\u0094\u001d\u0001\u0000\u0000\u0000\u0007-9?f\u007f\u0088\u0093";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}