// Generated from /home/sudip-kumar-saha/Desktop/CSE-310_Assignment/offline-3/antlr4-resources/antlr4-skeletons/cpp/C2105152Parser.g4 by ANTLR 4.13.1

    #include <bits/stdc++.h>
    #include "C2105152Lexer.h"
    #include "2105152_symbol_table.hpp"
    using namespace std;

    extern ofstream ParserLog;
    extern ofstream errorFile;
    extern int error_count;
    extern void logError(int line, const string& message);
    extern SymbolTable symbolTable;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class C2105152Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LINE_COMMENT=1, BLOCK_COMMENT=2, STRING=3, WS=4, IF=5, ELSE=6, FOR=7, 
		WHILE=8, PRINTLN=9, RETURN=10, INT=11, FLOAT=12, VOID=13, LPAREN=14, RPAREN=15, 
		LCURL=16, RCURL=17, LTHIRD=18, RTHIRD=19, SEMICOLON=20, COMMA=21, COLON=22, 
		GOTO=23, ADDOP=24, MULOP=25, INCOP=26, DECOP=27, NOT=28, RELOP=29, LOGICOP=30, 
		ASSIGNOP=31, ID=32, CONST_INT=33, CONST_FLOAT=34, ERROR=35, ERROR_CHAR=36;
	public static final int
		RULE_start = 0, RULE_program = 1, RULE_unit = 2, RULE_func_declaration = 3, 
		RULE_func_definition = 4, RULE_parameter_list = 5, RULE_compound_statement = 6, 
		RULE_var_declaration = 7, RULE_type_specifier = 8, RULE_declaration_list = 9, 
		RULE_statements = 10, RULE_statement = 11, RULE_expression_statement = 12, 
		RULE_variable = 13, RULE_expression = 14, RULE_logic_expression = 15, 
		RULE_rel_expression = 16, RULE_simple_expression = 17, RULE_term = 18, 
		RULE_unary_expression = 19, RULE_factor = 20, RULE_argument_list = 21, 
		RULE_arguments = 22, RULE_goto_statement = 23, RULE_label_statement = 24;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "program", "unit", "func_declaration", "func_definition", "parameter_list", 
			"compound_statement", "var_declaration", "type_specifier", "declaration_list", 
			"statements", "statement", "expression_statement", "variable", "expression", 
			"logic_expression", "rel_expression", "simple_expression", "term", "unary_expression", 
			"factor", "argument_list", "arguments", "goto_statement", "label_statement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, "'if'", "'else'", "'for'", "'while'", "'println'", 
			"'return'", "'int'", "'float'", "'void'", "'('", "')'", "'{'", "'}'", 
			"'['", "']'", "';'", "','", "':'", "'goto'", null, null, "'++'", "'--'", 
			"'!'", null, null, "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LINE_COMMENT", "BLOCK_COMMENT", "STRING", "WS", "IF", "ELSE", 
			"FOR", "WHILE", "PRINTLN", "RETURN", "INT", "FLOAT", "VOID", "LPAREN", 
			"RPAREN", "LCURL", "RCURL", "LTHIRD", "RTHIRD", "SEMICOLON", "COMMA", 
			"COLON", "GOTO", "ADDOP", "MULOP", "INCOP", "DECOP", "NOT", "RELOP", 
			"LOGICOP", "ASSIGNOP", "ID", "CONST_INT", "CONST_FLOAT", "ERROR", "ERROR_CHAR"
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
	public String getGrammarFileName() { return "C2105152Parser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    void writeToParserLog(const string msg) {
	        if (ParserLog.is_open()) {
	            ParserLog << msg << endl;
	            ParserLog.flush();
	        } else {
	            cerr << "Failed to write to ParserLog." << endl;
	        }
	    }

	    type stringToType(const string& typeStr) {
	    if (typeStr == "int") return type::INT;
	    if (typeStr == "float") return type::FLOAT;
	    if (typeStr == "void") return type::VOID;
	    logError(-1, "Unknown type: " + typeStr);
	    return type::INT;
	}

	public C2105152Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public ProgramContext program;
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			((StartContext)_localctx).program = program(0);

			          ostringstream logStream;
			          logStream << "Line " << ((StartContext)_localctx).program.lineNo <<": start : program\n"<<endl;
			          logStream<< symbolTable.printAllScopes();
			          logStream << "Total number of lines: " << ((StartContext)_localctx).program.lineNo << endl;
			          logStream << "Total number of errors: " << error_count << endl;
			         

			          writeToParserLog(logStream.str());
			      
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
	public static class ProgramContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public ProgramContext p;
		public UnitContext u;
		public UnitContext unit() {
			return getRuleContext(UnitContext.class,0);
		}
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		return program(0);
	}

	private ProgramContext program(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ProgramContext _localctx = new ProgramContext(_ctx, _parentState);
		ProgramContext _prevctx = _localctx;
		int _startState = 2;
		enterRecursionRule(_localctx, 2, RULE_program, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(54);
			((ProgramContext)_localctx).u = unit();

			        ((ProgramContext)_localctx).nameLine =  ((ProgramContext)_localctx).u.nameLine;
			        ((ProgramContext)_localctx).lineNo =  ((ProgramContext)_localctx).u.lineNo;

			        ostringstream logStream;
			       
			        logStream << "Line " << ((ProgramContext)_localctx).u.lineNo<<": program : unit\n\n" << endl;
			        logStream << ((ProgramContext)_localctx).u.nameLine << endl;
			   

			        writeToParserLog(logStream.str());
			    
			}
			_ctx.stop = _input.LT(-1);
			setState(63);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ProgramContext(_parentctx, _parentState);
					_localctx.p = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_program);
					setState(57);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(58);
					((ProgramContext)_localctx).u = unit();

					                  ((ProgramContext)_localctx).nameLine =  ((ProgramContext)_localctx).p.nameLine + "\n" + ((ProgramContext)_localctx).u.nameLine;
					                  ((ProgramContext)_localctx).lineNo =  ((ProgramContext)_localctx).u.lineNo;

					                  ostringstream logStream;
					                  
					                  logStream << "Line " << ((ProgramContext)_localctx).u.lineNo <<": program : program unit\n\n" <<  endl;
					                  logStream << ((ProgramContext)_localctx).p.nameLine << endl;
					                  logStream << ((ProgramContext)_localctx).u.nameLine << endl;

					                  writeToParserLog(logStream.str());
					              
					}
					} 
				}
				setState(65);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnitContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Var_declarationContext vd;
		public Func_declarationContext fdec;
		public Func_definitionContext fdef;
		public Var_declarationContext var_declaration() {
			return getRuleContext(Var_declarationContext.class,0);
		}
		public Func_declarationContext func_declaration() {
			return getRuleContext(Func_declarationContext.class,0);
		}
		public Func_definitionContext func_definition() {
			return getRuleContext(Func_definitionContext.class,0);
		}
		public UnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unit; }
	}

	public final UnitContext unit() throws RecognitionException {
		UnitContext _localctx = new UnitContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_unit);
		try {
			setState(75);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				((UnitContext)_localctx).vd = var_declaration();

				        ((UnitContext)_localctx).nameLine =  ((UnitContext)_localctx).vd.nameLine;
				        ((UnitContext)_localctx).lineNo =  ((UnitContext)_localctx).vd.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((UnitContext)_localctx).vd.lineNo << ": unit : var_declaration\n\n";
				        logStream << ((UnitContext)_localctx).vd.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(69);
				((UnitContext)_localctx).fdec = func_declaration();

				        ((UnitContext)_localctx).nameLine =  ((UnitContext)_localctx).fdec.nameLine;
				        ((UnitContext)_localctx).lineNo =  ((UnitContext)_localctx).fdec.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((UnitContext)_localctx).fdec.lineNo << ": unit : func_declaration\n\n";
				        logStream << ((UnitContext)_localctx).fdec.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(72);
				((UnitContext)_localctx).fdef = func_definition();

				        ((UnitContext)_localctx).nameLine =  ((UnitContext)_localctx).fdef.nameLine;
				        ((UnitContext)_localctx).lineNo =  ((UnitContext)_localctx).fdef.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((UnitContext)_localctx).fdef.lineNo << ": unit : func_definition\n\n";
				        logStream << ((UnitContext)_localctx).fdef.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
	public static class Func_declarationContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Type_specifierContext ts;
		public Token ID;
		public Parameter_listContext pl;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C2105152Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(C2105152Parser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(C2105152Parser.SEMICOLON, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public Func_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_func_declaration; }
	}

	public final Func_declarationContext func_declaration() throws RecognitionException {
		Func_declarationContext _localctx = new Func_declarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_func_declaration);
		try {
			setState(92);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(77);
				((Func_declarationContext)_localctx).ts = type_specifier();
				setState(78);
				((Func_declarationContext)_localctx).ID = match(ID);
				setState(79);
				match(LPAREN);
				setState(80);
				((Func_declarationContext)_localctx).pl = parameter_list(0);
				setState(81);
				match(RPAREN);
				setState(82);
				match(SEMICOLON);

				        ((Func_declarationContext)_localctx).nameLine =  ((Func_declarationContext)_localctx).ts.nameLine + " " + ((Func_declarationContext)_localctx).ID->getText() + "(" + ((Func_declarationContext)_localctx).pl.nameLine + ");";
				        ((Func_declarationContext)_localctx).lineNo =  ((Func_declarationContext)_localctx).ts.lineNo;

				        ostringstream logStream;
				        string name = ((Func_declarationContext)_localctx).ID->getText();

				        if (symbolTable.lookup(name)) {
				            logError(_localctx.lineNo, "Multiple declaration of function '" + name + "'");
				        } else {
				            vector<pair<string, string>> paramList = ((Func_declarationContext)_localctx).pl.paramList;
				            int paramCount = paramList.size();
				            type* paramArr = new type[paramCount];

				            for (int i = 0; i < paramCount; ++i) {
				                const string& paramType = paramList[i].second;
				                if (paramType == "int") {
				                    paramArr[i] = type::INT;
				                } else if (paramType == "float") {
				                    paramArr[i] = type::FLOAT;
				                } else if (paramType == "void") {
				                    logError(_localctx.lineNo, "Invalid use of 'void' in parameter list");
				                }
				            }

				            type returnType = stringToType(((Func_declarationContext)_localctx).ts.nameLine);
				            symbolTable.insert(name, type::FUNCTION_DECLARATION, returnType, paramArr, paramCount);
				        }

				        logStream << "Line " << _localctx.lineNo
				                  <<  ": func_declaration : type_specifier ID LPAREN parameter_list RPAREN SEMICOLON\n\n"<< _localctx.nameLine << "\n";

				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(85);
				((Func_declarationContext)_localctx).ts = type_specifier();
				setState(86);
				((Func_declarationContext)_localctx).ID = match(ID);
				setState(87);
				match(LPAREN);
				setState(88);
				match(RPAREN);
				setState(89);
				match(SEMICOLON);

				        ((Func_declarationContext)_localctx).nameLine =  ((Func_declarationContext)_localctx).ts.nameLine + " " + ((Func_declarationContext)_localctx).ID->getText() + "();";
				        ((Func_declarationContext)_localctx).lineNo =  ((Func_declarationContext)_localctx).ts.lineNo;

				        ostringstream logStream;
				        string name = ((Func_declarationContext)_localctx).ID->getText();

				        if (symbolTable.lookup(name)) {
				            logError(_localctx.lineNo, "Multiple declaration of function '" + name + "'");
				        } else {
				            type returnType = stringToType(((Func_declarationContext)_localctx).ts.nameLine);
				            symbolTable.insert(name, type::FUNCTION_DECLARATION, returnType);
				        }

				        logStream << "Line " << _localctx.lineNo
				                  << ": func_declaration : type_specifier ID LPAREN RPAREN SEMICOLON\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
	public static class Func_definitionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Type_specifierContext ts;
		public Token ID;
		public Parameter_listContext pl;
		public Compound_statementContext cs;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C2105152Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(C2105152Parser.RPAREN, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public Compound_statementContext compound_statement() {
			return getRuleContext(Compound_statementContext.class,0);
		}
		public Func_definitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_func_definition; }
	}

	public final Func_definitionContext func_definition() throws RecognitionException {
		Func_definitionContext _localctx = new Func_definitionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_func_definition);
		try {
			setState(109);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(94);
				((Func_definitionContext)_localctx).ts = type_specifier();
				setState(95);
				((Func_definitionContext)_localctx).ID = match(ID);
				setState(96);
				match(LPAREN);
				setState(97);
				((Func_definitionContext)_localctx).pl = parameter_list(0);
				setState(98);
				match(RPAREN);
				setState(99);
				((Func_definitionContext)_localctx).cs = compound_statement(((Func_definitionContext)_localctx).pl.paramList, ((Func_definitionContext)_localctx).pl.lineNo);

				        ((Func_definitionContext)_localctx).nameLine =  ((Func_definitionContext)_localctx).ts.nameLine + " " + ((Func_definitionContext)_localctx).ID->getText() + "(" + ((Func_definitionContext)_localctx).pl.nameLine + ")" + ((Func_definitionContext)_localctx).cs.nameLine;
				        ((Func_definitionContext)_localctx).lineNo =  ((Func_definitionContext)_localctx).cs.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((Func_definitionContext)_localctx).cs.lineNo << ": func_definition : type_specifier ID LPAREN parameter_list RPAREN compound_statement\n";
				        writeToParserLog(logStream.str());

				        SymbolInfo* symbolInfo = symbolTable.lookup(((Func_definitionContext)_localctx).ID->getText());
				        if (!symbolInfo)
				            symbolInfo = symbolTable.lookupCurrent(((Func_definitionContext)_localctx).ID->getText());

				        type returnType = stringToType(((Func_definitionContext)_localctx).ts.nameLine);
				        int paramCount = ((Func_definitionContext)_localctx).pl.paramList.size();
				        type* paramArr = new type[paramCount];

				        for (int i = 0; i < paramCount; ++i) {
				            const string& paramType = ((Func_definitionContext)_localctx).pl.paramList[i].second;
				            if (paramType == "int") {
				                paramArr[i] = type::INT;
				            } else if (paramType == "float") {
				                paramArr[i] = type::FLOAT;
				            } else if (paramType == "void") {
				                logError(((Func_definitionContext)_localctx).pl.lineNo, "Void function used in parameter");
				            } else {
				                logError(((Func_definitionContext)_localctx).pl.lineNo, to_string(i + 1) + "th parameter's name not given in function definition " + ((Func_definitionContext)_localctx).ID->getText());
				            }
				        }

				        if (symbolInfo) {
				            if (symbolInfo->getType() == type::FUNCTION_DECLARATION) {
				                bool matchError = false;
				                type* param_dec = symbolInfo->getParamTypesArr();
				                int decCount = symbolInfo->getParamCount();

				                for (int i = 0; i < paramCount && i < decCount; ++i) {
				                    if (param_dec[i] != paramArr[i]) {
				                        matchError = true;
				                        break;
				                    }
				                }

				                if (symbolInfo->getReturnType() != returnType) {
				                    logError(((Func_definitionContext)_localctx).ts.lineNo, "Return type mismatch with function declaration in function " + ((Func_definitionContext)_localctx).ID->getText());
				                } else if (decCount != paramCount) {
				                    logError(((Func_definitionContext)_localctx).ts.lineNo, "Total number of arguments mismatch with declaration in " + ((Func_definitionContext)_localctx).ID->getText());
				                } else if (matchError) {
				                    logError(((Func_definitionContext)_localctx).ts.lineNo, "Parameter mismatch with function declaration in function " + ((Func_definitionContext)_localctx).ID->getText());
				                } else {
				                    symbolTable.insert(((Func_definitionContext)_localctx).ID->getText(), type::FUNCTION, returnType, paramArr, paramCount);
				                }
				            } else {
				                logError(((Func_definitionContext)_localctx).ts.lineNo, "Multiple declaration of " + ((Func_definitionContext)_localctx).ID->getText());
				            }
				        } else {
				            bool fineError = true;
				            for (int i = 0; i < paramCount; ++i) {
				                if (((Func_definitionContext)_localctx).pl.paramList[i].first == "") {
				                    fineError = false;
				                    logError(((Func_definitionContext)_localctx).pl.lineNo, to_string(i + 1) + "th parameter's name not given in function definition " + ((Func_definitionContext)_localctx).ID->getText());
				                    break;
				                }
				            }
				            if (fineError)
				                symbolTable.insert(((Func_definitionContext)_localctx).ID->getText(), type::FUNCTION, returnType, paramArr, paramCount);
				        }
				        writeToParserLog(_localctx.nameLine + "\n");
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(102);
				((Func_definitionContext)_localctx).ts = type_specifier();
				setState(103);
				((Func_definitionContext)_localctx).ID = match(ID);
				setState(104);
				match(LPAREN);
				setState(105);
				match(RPAREN);
				setState(106);
				((Func_definitionContext)_localctx).cs = compound_statement(vector<pair<string, string>>(), ((Func_definitionContext)_localctx).ID->getLine());

				        ((Func_definitionContext)_localctx).nameLine =  ((Func_definitionContext)_localctx).ts.nameLine + " " + ((Func_definitionContext)_localctx).ID->getText() + "()" + ((Func_definitionContext)_localctx).cs.nameLine;
				        ((Func_definitionContext)_localctx).lineNo =  ((Func_definitionContext)_localctx).cs.lineNo;

				        SymbolInfo* symbolInfo = symbolTable.lookup(((Func_definitionContext)_localctx).ID->getText());
				        if (!symbolInfo)
				            symbolInfo = symbolTable.lookupCurrent(((Func_definitionContext)_localctx).ID->getText());

				        type returnType = stringToType(((Func_definitionContext)_localctx).ts.nameLine);

				        if (symbolInfo) {
				            if (symbolInfo->getType() == type::FUNCTION_DECLARATION) {
				                int decCount = symbolInfo->getParamCount();
				                if (symbolInfo->getReturnType() != returnType) {
				                    logError(((Func_definitionContext)_localctx).ts.lineNo, "Return type mismatch with function declaration in function " + ((Func_definitionContext)_localctx).ID->getText());
				                } else if (decCount != 0) {
				                    logError(((Func_definitionContext)_localctx).ts.lineNo, "Total number of arguments mismatch with declaration in " + ((Func_definitionContext)_localctx).ID->getText());
				                } else {
				                    symbolTable.insert(((Func_definitionContext)_localctx).ID->getText(), type::FUNCTION, returnType, nullptr, 0);
				                }
				            } else {
				                logError(((Func_definitionContext)_localctx).ts.lineNo, "Multiple declaration of " + ((Func_definitionContext)_localctx).ID->getText());
				            }
				        } else {
				            symbolTable.insert(((Func_definitionContext)_localctx).ID->getText(), type::FUNCTION, returnType, nullptr, 0);
				        }
				        ostringstream logStream;
				        logStream << "Line " << ((Func_definitionContext)_localctx).cs.lineNo << ": func_definition : type_specifier ID LPAREN RPAREN compound_statement\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
	public static class Parameter_listContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public vector<pair<string, string>> paramList;
		public Parameter_listContext pl;
		public Type_specifierContext ts;
		public Token ID;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(C2105152Parser.COMMA, 0); }
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public Parameter_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter_list; }
	}

	public final Parameter_listContext parameter_list() throws RecognitionException {
		return parameter_list(0);
	}

	private Parameter_listContext parameter_list(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Parameter_listContext _localctx = new Parameter_listContext(_ctx, _parentState);
		Parameter_listContext _prevctx = _localctx;
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_parameter_list, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(112);
				((Parameter_listContext)_localctx).ts = type_specifier();
				setState(113);
				((Parameter_listContext)_localctx).ID = match(ID);

				        ((Parameter_listContext)_localctx).nameLine =  ((Parameter_listContext)_localctx).ts.nameLine + " " + ((Parameter_listContext)_localctx).ID->getText();
				        ((Parameter_listContext)_localctx).lineNo =  ((Parameter_listContext)_localctx).ts.lineNo;
				        ((Parameter_listContext)_localctx).paramList =  vector<pair<string, string>>();
				        _localctx.paramList.push_back(make_pair(((Parameter_listContext)_localctx).ID->getText(), ((Parameter_listContext)_localctx).ts.nameLine));
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": parameter_list : type_specifier ID\n\n"
				                  << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				{
				setState(116);
				((Parameter_listContext)_localctx).ts = type_specifier();

				        ((Parameter_listContext)_localctx).nameLine =  ((Parameter_listContext)_localctx).ts.nameLine;
				        ((Parameter_listContext)_localctx).lineNo =  ((Parameter_listContext)_localctx).ts.lineNo;
				        ((Parameter_listContext)_localctx).paramList =  vector<pair<string, string>>();
				        _localctx.paramList.push_back(make_pair("", ((Parameter_listContext)_localctx).ts.nameLine));
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": parameter_list : type_specifier\n\n"
				                  << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 3:
				{
				setState(119);
				matchWildcard();


				        logError(getCurrentToken()->getLine(), "syntax error in parameter list");

				        //recover();

				    
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(136);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(134);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
					case 1:
						{
						_localctx = new Parameter_listContext(_parentctx, _parentState);
						_localctx.pl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_parameter_list);
						setState(123);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(124);
						match(COMMA);
						setState(125);
						((Parameter_listContext)_localctx).ts = type_specifier();
						setState(126);
						((Parameter_listContext)_localctx).ID = match(ID);

						                  ((Parameter_listContext)_localctx).nameLine =  ((Parameter_listContext)_localctx).pl.nameLine + "," + ((Parameter_listContext)_localctx).ts.nameLine + " " + ((Parameter_listContext)_localctx).ID->getText();
						                  ((Parameter_listContext)_localctx).lineNo =  ((Parameter_listContext)_localctx).ts.lineNo;
						                  ((Parameter_listContext)_localctx).paramList =  ((Parameter_listContext)_localctx).pl.paramList;
						                  // checking for duplicate parameter names
						                  for(const auto& param : _localctx.paramList) {
						                      if (param.first == ((Parameter_listContext)_localctx).ID->getText()) {
						                          logError(_localctx.lineNo, "Multiple declaration of " + ((Parameter_listContext)_localctx).ID->getText() + " in parameter");
						                      }
						                  }
						                  _localctx.paramList.push_back(make_pair(((Parameter_listContext)_localctx).ID->getText(), ((Parameter_listContext)_localctx).ts.nameLine));
						                  ostringstream logStream;
						                  logStream << "Line " << _localctx.lineNo << ": parameter_list : parameter_list COMMA type_specifier ID\n\n"
						                            << _localctx.nameLine << "\n";
						                  writeToParserLog(logStream.str());
						              
						}
						break;
					case 2:
						{
						_localctx = new Parameter_listContext(_parentctx, _parentState);
						_localctx.pl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_parameter_list);
						setState(129);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(130);
						match(COMMA);
						setState(131);
						((Parameter_listContext)_localctx).ts = type_specifier();

						                  ((Parameter_listContext)_localctx).nameLine =  ((Parameter_listContext)_localctx).pl.nameLine + "," + ((Parameter_listContext)_localctx).ts.nameLine;
						                  ((Parameter_listContext)_localctx).lineNo =  ((Parameter_listContext)_localctx).ts.lineNo;
						                  ((Parameter_listContext)_localctx).paramList =  ((Parameter_listContext)_localctx).pl.paramList;
						                  _localctx.paramList.push_back(make_pair("", ((Parameter_listContext)_localctx).ts.nameLine));
						                  ostringstream logStream;
						                  logStream << "Line " << _localctx.lineNo << ": parameter_list : parameter_list COMMA type_specifier\n\n"
						                            << _localctx.nameLine << "\n";
						                  writeToParserLog(logStream.str());
						              
						}
						break;
					}
					} 
				}
				setState(138);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Compound_statementContext extends ParserRuleContext {
		public vector<pair<string, string>> paramList;
		public int lineNo_;
		public string nameLine;
		public int lineNo;
		public StatementsContext s;
		public Token RCURL;
		public Token LCURL;
		public TerminalNode LCURL() { return getToken(C2105152Parser.LCURL, 0); }
		public TerminalNode RCURL() { return getToken(C2105152Parser.RCURL, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public Compound_statementContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public Compound_statementContext(ParserRuleContext parent, int invokingState, vector<pair<string, string>> paramList, int lineNo_) {
			super(parent, invokingState);
			this.paramList = paramList;
			this.lineNo_ = lineNo_;
		}
		@Override public int getRuleIndex() { return RULE_compound_statement; }
	}

	public final Compound_statementContext compound_statement(vector<pair<string, string>> paramList,int lineNo_) throws RecognitionException {
		Compound_statementContext _localctx = new Compound_statementContext(_ctx, getState(), paramList, lineNo_);
		enterRule(_localctx, 12, RULE_compound_statement);
		try {
			setState(148);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{

				        symbolTable.enterScope();
				        for(const auto& param : _localctx.paramList) {
				            if (param.first != "" && symbolTable.lookupCurrent(param.first)) {
				                logError(lineNo_, "Multiple declaration of " + param.first + " in parameter");
				            } else if (param.first != "") {
				                type paramType = stringToType(param.second);
				                if(paramType == type::VOID) {
				                    logError(lineNo_, "Variable type cannot be void");
				                } else {
				                    symbolTable.insert(param.first, paramType);
				                }
				            }
				        }
				    
				setState(140);
				match(LCURL);
				setState(141);
				((Compound_statementContext)_localctx).s = statements(0);
				setState(142);
				((Compound_statementContext)_localctx).RCURL = match(RCURL);

				        ((Compound_statementContext)_localctx).nameLine =  "{\n" + ((Compound_statementContext)_localctx).s.nameLine + "\n}\n";
				        ((Compound_statementContext)_localctx).lineNo =  ((Compound_statementContext)_localctx).RCURL->getLine();
				        writeToParserLog("Line " + to_string(((Compound_statementContext)_localctx).RCURL->getLine()) + ": compound_statement : LCURL statements RCURL\n\n" + _localctx.nameLine + "");
				        writeToParserLog(symbolTable.printAllScopes());
				        symbolTable.exitScope();
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(145);
				((Compound_statementContext)_localctx).LCURL = match(LCURL);
				setState(146);
				match(RCURL);

				        ((Compound_statementContext)_localctx).nameLine =  "{}\n";
				        ((Compound_statementContext)_localctx).lineNo =  ((Compound_statementContext)_localctx).LCURL->getLine();
				        writeToParserLog("Line " + to_string(((Compound_statementContext)_localctx).LCURL->getLine()) + ": compound_statement : LCURL RCURL\n\n" + _localctx.nameLine + "\n");
				        symbolTable.exitScope();
				    
				}
				break;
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
	public static class Var_declarationContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Type_specifierContext ts;
		public Declaration_listContext dl;
		public TerminalNode SEMICOLON() { return getToken(C2105152Parser.SEMICOLON, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Declaration_listContext declaration_list() {
			return getRuleContext(Declaration_listContext.class,0);
		}
		public Var_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_declaration; }
	}

	public final Var_declarationContext var_declaration() throws RecognitionException {
		Var_declarationContext _localctx = new Var_declarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_var_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(150);
			((Var_declarationContext)_localctx).ts = type_specifier();
			setState(151);
			((Var_declarationContext)_localctx).dl = declaration_list(0);
			setState(152);
			match(SEMICOLON);

			        ((Var_declarationContext)_localctx).nameLine =  ((Var_declarationContext)_localctx).ts.nameLine + " " + ((Var_declarationContext)_localctx).dl.nameLine + ";";
			        ((Var_declarationContext)_localctx).lineNo =  ((Var_declarationContext)_localctx).ts.lineNo;

			        ostringstream logStream;
			        logStream << "Line " << ((Var_declarationContext)_localctx).ts.lineNo << ": var_declaration : type_specifier declaration_list SEMICOLON\n";

			        for (const auto& var : ((Var_declarationContext)_localctx).dl.var_list) {
			            string var_name = var.first;
			            string var_type = var.second;
			            if (symbolTable.lookupCurrent(var_name)) {
			                logError(_localctx.lineNo, "Multiple declaration of '" + var_name + "'");
			            } else {
			                if (var_type == "") {
			                    type baseType = stringToType(((Var_declarationContext)_localctx).ts.nameLine);
			                    if (baseType == type::VOID) {
			                        logError(_localctx.lineNo, "Variable type cannot be void");
			                    } else {
			                        symbolTable.insert(var_name, baseType);
			                    }
			                } else if (var_type == "array") {
			                    type baseType = stringToType(((Var_declarationContext)_localctx).ts.nameLine);
			                    if (baseType == type::VOID) {
			                        logError(_localctx.lineNo, "Variable type cannot be void");
			                    } else if (baseType == type::INT) {
			                        symbolTable.insert(var_name, type::INT_ARRAY);
			                    } else if (baseType == type::FLOAT) {
			                        symbolTable.insert(var_name, type::FLOAT_ARRAY);
			                    }
			                }
			            }
			        }
			        logStream << _localctx.nameLine << "\n";
			        writeToParserLog(logStream.str());
			    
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
	public static class Type_specifierContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Token INT;
		public Token FLOAT;
		public Token VOID;
		public TerminalNode INT() { return getToken(C2105152Parser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(C2105152Parser.FLOAT, 0); }
		public TerminalNode VOID() { return getToken(C2105152Parser.VOID, 0); }
		public Type_specifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_specifier; }
	}

	public final Type_specifierContext type_specifier() throws RecognitionException {
		Type_specifierContext _localctx = new Type_specifierContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_type_specifier);
		try {
			setState(161);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				enterOuterAlt(_localctx, 1);
				{
				setState(155);
				((Type_specifierContext)_localctx).INT = match(INT);

				        ((Type_specifierContext)_localctx).nameLine =  ((Type_specifierContext)_localctx).INT->getText();
				        ((Type_specifierContext)_localctx).lineNo =  ((Type_specifierContext)_localctx).INT->getLine();
				        ostringstream logStream;
				        logStream << "Line " << ((Type_specifierContext)_localctx).INT->getLine() << ": type_specifier : INT\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(157);
				((Type_specifierContext)_localctx).FLOAT = match(FLOAT);

				        ((Type_specifierContext)_localctx).nameLine =  ((Type_specifierContext)_localctx).FLOAT->getText();
				        ((Type_specifierContext)_localctx).lineNo =  ((Type_specifierContext)_localctx).FLOAT->getLine();
				        ostringstream logStream;
				        logStream << "Line " << ((Type_specifierContext)_localctx).FLOAT->getLine() << ": type_specifier : FLOAT\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case VOID:
				enterOuterAlt(_localctx, 3);
				{
				setState(159);
				((Type_specifierContext)_localctx).VOID = match(VOID);

				        ((Type_specifierContext)_localctx).nameLine =  ((Type_specifierContext)_localctx).VOID->getText();
				        ((Type_specifierContext)_localctx).lineNo =  ((Type_specifierContext)_localctx).VOID->getLine();
				        ostringstream logStream;
				        logStream << "Line " << ((Type_specifierContext)_localctx).VOID->getLine() << ": type_specifier : VOID\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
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
	public static class Declaration_listContext extends ParserRuleContext {
		public string nameLine;
		public vector<pair<string, string>> var_list;
		public Declaration_listContext dl;
		public Token ID;
		public Token CONST_INT;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode LTHIRD() { return getToken(C2105152Parser.LTHIRD, 0); }
		public TerminalNode CONST_INT() { return getToken(C2105152Parser.CONST_INT, 0); }
		public TerminalNode RTHIRD() { return getToken(C2105152Parser.RTHIRD, 0); }
		public TerminalNode COMMA() { return getToken(C2105152Parser.COMMA, 0); }
		public Declaration_listContext declaration_list() {
			return getRuleContext(Declaration_listContext.class,0);
		}
		public Declaration_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration_list; }
	}

	public final Declaration_listContext declaration_list() throws RecognitionException {
		return declaration_list(0);
	}

	private Declaration_listContext declaration_list(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Declaration_listContext _localctx = new Declaration_listContext(_ctx, _parentState);
		Declaration_listContext _prevctx = _localctx;
		int _startState = 18;
		enterRecursionRule(_localctx, 18, RULE_declaration_list, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(173);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				{
				setState(164);
				((Declaration_listContext)_localctx).ID = match(ID);

				        ((Declaration_listContext)_localctx).nameLine =  ((Declaration_listContext)_localctx).ID->getText();
				        ((Declaration_listContext)_localctx).var_list =  vector<pair<string, string>>();
				        _localctx.var_list.push_back(make_pair(((Declaration_listContext)_localctx).ID->getText(), ""));
				        ostringstream logStream;
				        logStream << "Line " << ((Declaration_listContext)_localctx).ID->getLine() << ": declaration_list : ID\n\n"
				                  << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				{
				setState(166);
				((Declaration_listContext)_localctx).ID = match(ID);
				setState(167);
				match(LTHIRD);
				setState(168);
				((Declaration_listContext)_localctx).CONST_INT = match(CONST_INT);
				setState(169);
				match(RTHIRD);

				        ((Declaration_listContext)_localctx).nameLine =  ((Declaration_listContext)_localctx).ID->getText() + "[" + ((Declaration_listContext)_localctx).CONST_INT->getText() + "]";
				        ((Declaration_listContext)_localctx).var_list =  vector<pair<string, string>>();
				        _localctx.var_list.push_back(make_pair(((Declaration_listContext)_localctx).ID->getText(), "array"));
				        ostringstream logStream;
				        logStream << "Line " << ((Declaration_listContext)_localctx).ID->getLine() << ": declaration_list : ID LTHIRD CONST_INT RTHIRD\n\n"
				                  << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 3:
				{
				setState(171);
				matchWildcard();


				        logError(getCurrentToken()->getLine(), "syntax error, unexpected ADDOP, expecting RPAREN or COMMA");
				    
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(188);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(186);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
					case 1:
						{
						_localctx = new Declaration_listContext(_parentctx, _parentState);
						_localctx.dl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_declaration_list);
						setState(175);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(176);
						match(COMMA);
						setState(177);
						((Declaration_listContext)_localctx).ID = match(ID);

						                  ((Declaration_listContext)_localctx).nameLine =  ((Declaration_listContext)_localctx).dl.nameLine + "," + ((Declaration_listContext)_localctx).ID->getText();
						                  ((Declaration_listContext)_localctx).var_list =  ((Declaration_listContext)_localctx).dl.var_list;
						                  _localctx.var_list.push_back(make_pair(((Declaration_listContext)_localctx).ID->getText(), ""));
						                  ostringstream logStream;
						                  logStream << "Line " << ((Declaration_listContext)_localctx).ID->getLine() << ": declaration_list : declaration_list COMMA ID\n\n"
						                            << _localctx.nameLine << "\n";
						                  writeToParserLog(logStream.str());
						              
						}
						break;
					case 2:
						{
						_localctx = new Declaration_listContext(_parentctx, _parentState);
						_localctx.dl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_declaration_list);
						setState(179);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(180);
						match(COMMA);
						setState(181);
						((Declaration_listContext)_localctx).ID = match(ID);
						setState(182);
						match(LTHIRD);
						setState(183);
						((Declaration_listContext)_localctx).CONST_INT = match(CONST_INT);
						setState(184);
						match(RTHIRD);

						                  ((Declaration_listContext)_localctx).nameLine =  ((Declaration_listContext)_localctx).dl.nameLine + "," + ((Declaration_listContext)_localctx).ID->getText() + "[" + ((Declaration_listContext)_localctx).CONST_INT->getText() + "]";
						                  ((Declaration_listContext)_localctx).var_list =  ((Declaration_listContext)_localctx).dl.var_list;
						                  _localctx.var_list.push_back(make_pair(((Declaration_listContext)_localctx).ID->getText(), "array"));
						                  ostringstream logStream;
						                  logStream << "Line " << ((Declaration_listContext)_localctx).ID->getLine() << ": declaration_list : declaration_list COMMA ID LTHIRD CONST_INT RTHIRD\n\n"
						                            << _localctx.nameLine << "\n";
						                  writeToParserLog(logStream.str());
						              
						}
						break;
					}
					} 
				}
				setState(190);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementsContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public StatementsContext st;
		public StatementContext s;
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
	}

	public final StatementsContext statements() throws RecognitionException {
		return statements(0);
	}

	private StatementsContext statements(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		StatementsContext _localctx = new StatementsContext(_ctx, _parentState);
		StatementsContext _prevctx = _localctx;
		int _startState = 20;
		enterRecursionRule(_localctx, 20, RULE_statements, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(192);
			((StatementsContext)_localctx).s = statement();

			        ((StatementsContext)_localctx).nameLine =  ((StatementsContext)_localctx).s.nameLine;
			        ((StatementsContext)_localctx).lineNo =  ((StatementsContext)_localctx).s.lineNo;
			        ostringstream logStream;
			        logStream << "Line " << ((StatementsContext)_localctx).s.lineNo << ": statements : statement\n\n" << _localctx.nameLine << "\n\n";
			        writeToParserLog(logStream.str());
			    
			}
			_ctx.stop = _input.LT(-1);
			setState(201);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new StatementsContext(_parentctx, _parentState);
					_localctx.st = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_statements);
					setState(195);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(196);
					((StatementsContext)_localctx).s = statement();

					                  ((StatementsContext)_localctx).nameLine =  ((StatementsContext)_localctx).st.nameLine + "\n" + ((StatementsContext)_localctx).s.nameLine;
					                  ((StatementsContext)_localctx).lineNo =  ((StatementsContext)_localctx).s.lineNo;
					                  ostringstream logStream;
					                  logStream << "Line " << ((StatementsContext)_localctx).s.lineNo << ": statements : statements statement\n\n" << _localctx.nameLine << "\n\n";
					                  writeToParserLog(logStream.str());
					              
					}
					} 
				}
				setState(203);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Var_declarationContext vd;
		public Expression_statementContext es;
		public Compound_statementContext cs;
		public Token FOR;
		public Expression_statementContext es1;
		public Expression_statementContext es2;
		public ExpressionContext e;
		public StatementContext s;
		public Token IF;
		public StatementContext s1;
		public StatementContext s2;
		public Token WHILE;
		public Token PRINTLN;
		public Token ID;
		public Token RETURN;
		public Label_statementContext ls;
		public Goto_statementContext gs;
		public Var_declarationContext var_declaration() {
			return getRuleContext(Var_declarationContext.class,0);
		}
		public List<Expression_statementContext> expression_statement() {
			return getRuleContexts(Expression_statementContext.class);
		}
		public Expression_statementContext expression_statement(int i) {
			return getRuleContext(Expression_statementContext.class,i);
		}
		public Compound_statementContext compound_statement() {
			return getRuleContext(Compound_statementContext.class,0);
		}
		public TerminalNode FOR() { return getToken(C2105152Parser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(C2105152Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(C2105152Parser.RPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode IF() { return getToken(C2105152Parser.IF, 0); }
		public TerminalNode ELSE() { return getToken(C2105152Parser.ELSE, 0); }
		public TerminalNode WHILE() { return getToken(C2105152Parser.WHILE, 0); }
		public TerminalNode PRINTLN() { return getToken(C2105152Parser.PRINTLN, 0); }
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode SEMICOLON() { return getToken(C2105152Parser.SEMICOLON, 0); }
		public TerminalNode RETURN() { return getToken(C2105152Parser.RETURN, 0); }
		public Label_statementContext label_statement() {
			return getRuleContext(Label_statementContext.class,0);
		}
		public Goto_statementContext goto_statement() {
			return getRuleContext(Goto_statementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_statement);
		try {
			setState(262);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(204);
				((StatementContext)_localctx).vd = var_declaration();

				        ((StatementContext)_localctx).nameLine =  ((StatementContext)_localctx).vd.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).vd.lineNo;
				        ostringstream logStream;
				        logStream << "Line " << ((StatementContext)_localctx).vd.lineNo << ": statement : var_declaration\n\n" << ((StatementContext)_localctx).vd.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(207);
				((StatementContext)_localctx).es = expression_statement();

				        ((StatementContext)_localctx).nameLine =  ((StatementContext)_localctx).es.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).es.lineNo;
				        ostringstream logStream;
				        logStream << "Line " << ((StatementContext)_localctx).es.lineNo << ": statement : expression_statement\n\n" << ((StatementContext)_localctx).es.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(210);
				((StatementContext)_localctx).cs = compound_statement(vector<pair<string, string>>(), 0);

				        ((StatementContext)_localctx).nameLine =  ((StatementContext)_localctx).cs.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).cs.lineNo;
				        ostringstream logStream;
				        logStream << "Line " << ((StatementContext)_localctx).cs.lineNo << ": statement : compound_statement\n\n" << ((StatementContext)_localctx).cs.nameLine << "";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(213);
				((StatementContext)_localctx).FOR = match(FOR);
				setState(214);
				match(LPAREN);
				setState(215);
				((StatementContext)_localctx).es1 = expression_statement();
				setState(216);
				((StatementContext)_localctx).es2 = expression_statement();
				setState(217);
				((StatementContext)_localctx).e = expression();
				setState(218);
				match(RPAREN);
				setState(219);
				((StatementContext)_localctx).s = statement();

				        ((StatementContext)_localctx).nameLine =  "for(" + ((StatementContext)_localctx).es1.nameLine + ((StatementContext)_localctx).es2.nameLine + ((StatementContext)_localctx).e.nameLine + ")" + ((StatementContext)_localctx).s.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).FOR->getLine();
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : FOR LPAREN expression_statement expression_statement expression RPAREN statement\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(222);
				((StatementContext)_localctx).IF = match(IF);
				setState(223);
				match(LPAREN);
				setState(224);
				((StatementContext)_localctx).e = expression();
				setState(225);
				match(RPAREN);
				setState(226);
				((StatementContext)_localctx).s = statement();

				        ((StatementContext)_localctx).nameLine =  "if (" + ((StatementContext)_localctx).e.nameLine + ")" + ((StatementContext)_localctx).s.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).IF->getLine();
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : IF LPAREN expression RPAREN statement\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				        if (((StatementContext)_localctx).e.returnType == type::VOID) {
				            logError(_localctx.lineNo, "Void function used in expression");
				        }
				    
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(229);
				((StatementContext)_localctx).IF = match(IF);
				setState(230);
				match(LPAREN);
				setState(231);
				((StatementContext)_localctx).e = expression();
				setState(232);
				match(RPAREN);
				setState(233);
				((StatementContext)_localctx).s1 = statement();
				setState(234);
				match(ELSE);
				setState(235);
				((StatementContext)_localctx).s2 = statement();

				        ((StatementContext)_localctx).nameLine =  "if (" + ((StatementContext)_localctx).e.nameLine + ")" + ((StatementContext)_localctx).s1.nameLine + "else\n" + ((StatementContext)_localctx).s2.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).IF->getLine();
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : IF LPAREN expression RPAREN statement ELSE statement\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				        if (((StatementContext)_localctx).e.returnType == type::VOID) {
				            logError(_localctx.lineNo, "Void function used in expression");
				        }
				    
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(238);
				((StatementContext)_localctx).WHILE = match(WHILE);
				setState(239);
				match(LPAREN);
				setState(240);
				((StatementContext)_localctx).e = expression();
				setState(241);
				match(RPAREN);
				setState(242);
				((StatementContext)_localctx).s = statement();

				        ((StatementContext)_localctx).nameLine =  "while (" + ((StatementContext)_localctx).e.nameLine + ")" + ((StatementContext)_localctx).s.nameLine;
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).WHILE->getLine();
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : WHILE LPAREN expression RPAREN statement\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				        if (((StatementContext)_localctx).e.returnType == type::VOID) {
				            logError(_localctx.lineNo, "Void function used in expression");
				        }
				    
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(245);
				((StatementContext)_localctx).PRINTLN = match(PRINTLN);
				setState(246);
				match(LPAREN);
				setState(247);
				((StatementContext)_localctx).ID = match(ID);
				setState(248);
				match(RPAREN);
				setState(249);
				match(SEMICOLON);

				        ((StatementContext)_localctx).nameLine =  "println(" + ((StatementContext)_localctx).ID->getText() + ");";
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).PRINTLN->getLine();
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : PRINTLN LPAREN ID RPAREN SEMICOLON\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(251);
				((StatementContext)_localctx).RETURN = match(RETURN);
				setState(252);
				((StatementContext)_localctx).e = expression();
				setState(253);
				match(SEMICOLON);

				        ((StatementContext)_localctx).nameLine =  "return " + ((StatementContext)_localctx).e.nameLine + ";";
				        ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).RETURN->getLine();
				        if (((StatementContext)_localctx).e.returnType == type::VOID) {
				            logError(_localctx.lineNo, "Void function used in expression");
				        }
				        ostringstream logStream;
				        logStream << "Line " << _localctx.lineNo << ": statement : RETURN expression SEMICOLON\n\n" << _localctx.nameLine << "\n\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(256);
				((StatementContext)_localctx).ls = label_statement();

				                ((StatementContext)_localctx).nameLine =  ((StatementContext)_localctx).ls.nameLine;
				                ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).ls.lineNo;
				                ostringstream logStream;
				                logStream << "Line " << ((StatementContext)_localctx).ls.lineNo << ": statement : label_statement\n\n" << ((StatementContext)_localctx).ls.nameLine << "\n";
				                writeToParserLog(logStream.str());
				            
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(259);
				((StatementContext)_localctx).gs = goto_statement();

				                ((StatementContext)_localctx).nameLine =  ((StatementContext)_localctx).gs.nameLine;
				                ((StatementContext)_localctx).lineNo =  ((StatementContext)_localctx).gs.lineNo;
				                ostringstream logStream;
				                logStream << "Line " << ((StatementContext)_localctx).gs.lineNo << ": statement : goto_statement\n\n" << ((StatementContext)_localctx).gs.nameLine << "\n";
				                writeToParserLog(logStream.str());
				            
				}
				break;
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
	public static class Expression_statementContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Token SEMICOLON;
		public ExpressionContext e;
		public TerminalNode SEMICOLON() { return getToken(C2105152Parser.SEMICOLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public Expression_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression_statement; }
	}

	public final Expression_statementContext expression_statement() throws RecognitionException {
		Expression_statementContext _localctx = new Expression_statementContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_expression_statement);
		try {
			setState(270);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(264);
				((Expression_statementContext)_localctx).SEMICOLON = match(SEMICOLON);

				        ((Expression_statementContext)_localctx).nameLine =  ";";
				        ((Expression_statementContext)_localctx).lineNo =  ((Expression_statementContext)_localctx).SEMICOLON->getLine();
				        ostringstream logStream;
				        logStream << "Line " << ((Expression_statementContext)_localctx).SEMICOLON->getLine() << ": expression_statement : SEMICOLON\n\n;\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(266);
				((Expression_statementContext)_localctx).e = expression();
				setState(267);
				match(SEMICOLON);

				        ((Expression_statementContext)_localctx).nameLine =  ((Expression_statementContext)_localctx).e.nameLine + ";";
				        ((Expression_statementContext)_localctx).lineNo =  ((Expression_statementContext)_localctx).e.lineNo;
				        ostringstream logStream;
				        logStream << "Line " << ((Expression_statementContext)_localctx).e.lineNo << ": expression_statement : expression SEMICOLON\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Token ID;
		public ExpressionContext e;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode LTHIRD() { return getToken(C2105152Parser.LTHIRD, 0); }
		public TerminalNode RTHIRD() { return getToken(C2105152Parser.RTHIRD, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_variable);
		try {
			setState(280);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(272);
				((VariableContext)_localctx).ID = match(ID);

				        ((VariableContext)_localctx).nameLine =  ((VariableContext)_localctx).ID->getText();
				        ((VariableContext)_localctx).lineNo =  ((VariableContext)_localctx).ID->getLine();

				        ostringstream logStream;
				        logStream << "Line " << ((VariableContext)_localctx).ID->getLine() << ": variable : ID\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        SymbolInfo* symbolInfo = symbolTable.lookup(((VariableContext)_localctx).ID->getText());
				        if (!symbolInfo) {
				            logError(((VariableContext)_localctx).ID->getLine(), "Undeclared variable " + ((VariableContext)_localctx).ID->getText());
				            ((VariableContext)_localctx).returnType =  type::NOT_FOUND;
				        } else if (symbolInfo->getType() == type::INT_ARRAY || symbolInfo->getType() == type::FLOAT_ARRAY) {
				            logError(((VariableContext)_localctx).ID->getLine(), "Type mismatch, " + ((VariableContext)_localctx).ID->getText() + " is an array");
				            ((VariableContext)_localctx).returnType =  symbolInfo->getType();
				        } else {
				            ((VariableContext)_localctx).returnType =  symbolInfo->getType();
				        }
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(274);
				((VariableContext)_localctx).ID = match(ID);
				setState(275);
				match(LTHIRD);
				setState(276);
				((VariableContext)_localctx).e = expression();
				setState(277);
				match(RTHIRD);

				        ((VariableContext)_localctx).nameLine =  ((VariableContext)_localctx).ID->getText() + "[" + ((VariableContext)_localctx).e.nameLine + "]";
				        ((VariableContext)_localctx).lineNo =  ((VariableContext)_localctx).ID->getLine();

				        ostringstream logStream;
				        logStream << "Line " << ((VariableContext)_localctx).ID->getLine() << ": variable : ID LTHIRD expression RTHIRD\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        SymbolInfo* symbolInfo = symbolTable.lookup(((VariableContext)_localctx).ID->getText());
				        if (!symbolInfo) {
				            logError(((VariableContext)_localctx).ID->getLine(), "Undeclared variable " + ((VariableContext)_localctx).ID->getText());
				            ((VariableContext)_localctx).returnType =  type::NOT_FOUND;
				        } else {
				            type variableType = symbolInfo->getType();
				            if (variableType == type::INT_ARRAY) {
				                ((VariableContext)_localctx).returnType =  type::INT;
				            } else if (variableType == type::FLOAT_ARRAY) {
				                ((VariableContext)_localctx).returnType =  type::FLOAT;
				            } else {
				                logError(((VariableContext)_localctx).ID->getLine(), ((VariableContext)_localctx).ID->getText() + " not an array");
				                ((VariableContext)_localctx).returnType =  type::NOT_FOUND;
				            }
				            if (((VariableContext)_localctx).e.returnType != type::INT) {
				                logError(((VariableContext)_localctx).ID->getLine(), "Expression inside third brackets not an integer");
				            }
				        }
				    
				}
				break;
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
	public static class ExpressionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Logic_expressionContext le;
		public VariableContext v;
		public Logic_expressionContext logic_expression() {
			return getRuleContext(Logic_expressionContext.class,0);
		}
		public TerminalNode ASSIGNOP() { return getToken(C2105152Parser.ASSIGNOP, 0); }
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_expression);
		try {
			setState(292);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(282);
				((ExpressionContext)_localctx).le = logic_expression();

				        ((ExpressionContext)_localctx).nameLine =  ((ExpressionContext)_localctx).le.nameLine;
				        ((ExpressionContext)_localctx).lineNo =  ((ExpressionContext)_localctx).le.lineNo;
				        ((ExpressionContext)_localctx).returnType =  ((ExpressionContext)_localctx).le.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((ExpressionContext)_localctx).le.lineNo << ": expression : logic_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(285);
				((ExpressionContext)_localctx).v = variable();
				setState(286);
				match(ASSIGNOP);
				setState(287);
				((ExpressionContext)_localctx).le = logic_expression();

				        ((ExpressionContext)_localctx).nameLine =  ((ExpressionContext)_localctx).v.nameLine + "=" + ((ExpressionContext)_localctx).le.nameLine;
				        ((ExpressionContext)_localctx).lineNo =  ((ExpressionContext)_localctx).v.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((ExpressionContext)_localctx).v.lineNo << ": expression : variable ASSIGNOP logic_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        if (((ExpressionContext)_localctx).v.returnType == type::NOT_FOUND || ((ExpressionContext)_localctx).le.returnType == type::NOT_FOUND) {
				            ((ExpressionContext)_localctx).returnType =  type::NOT_FOUND;
				        } else if (((ExpressionContext)_localctx).le.returnType == type::VOID) {
				            logError(((ExpressionContext)_localctx).v.lineNo, "Void function used in expression");
				            ((ExpressionContext)_localctx).returnType =  type::NOT_FOUND;
				        } else if (((ExpressionContext)_localctx).v.returnType == type::INT_ARRAY || ((ExpressionContext)_localctx).v.returnType == type::FLOAT_ARRAY) {
				            logError(((ExpressionContext)_localctx).v.lineNo, "Type mismatch, " + ((ExpressionContext)_localctx).v.nameLine + " is an array");
				            ((ExpressionContext)_localctx).returnType =  ((ExpressionContext)_localctx).v.returnType;
				        } else if (((ExpressionContext)_localctx).v.returnType == type::FLOAT && ((ExpressionContext)_localctx).le.returnType == type::INT) {
				            ((ExpressionContext)_localctx).returnType =  type::FLOAT;             // allowing  int to float conversion
				        } else if (((ExpressionContext)_localctx).v.returnType != ((ExpressionContext)_localctx).le.returnType) {
				            logError(((ExpressionContext)_localctx).v.lineNo, "Type Mismatch");
				            ((ExpressionContext)_localctx).returnType =  ((ExpressionContext)_localctx).v.returnType;
				        } else {
				            ((ExpressionContext)_localctx).returnType =  ((ExpressionContext)_localctx).v.returnType;
				        }
				    
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(290);
				matchWildcard();


				        logError(getCurrentToken()->getLine(), "syntax error, unexpected ASSIGNOP");

				        //recover();

				    
				}
				break;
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
	public static class Logic_expressionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Rel_expressionContext re;
		public Rel_expressionContext re1;
		public Token LOGICOP;
		public Rel_expressionContext re2;
		public List<Rel_expressionContext> rel_expression() {
			return getRuleContexts(Rel_expressionContext.class);
		}
		public Rel_expressionContext rel_expression(int i) {
			return getRuleContext(Rel_expressionContext.class,i);
		}
		public TerminalNode LOGICOP() { return getToken(C2105152Parser.LOGICOP, 0); }
		public Logic_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logic_expression; }
	}

	public final Logic_expressionContext logic_expression() throws RecognitionException {
		Logic_expressionContext _localctx = new Logic_expressionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_logic_expression);
		try {
			setState(302);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(294);
				((Logic_expressionContext)_localctx).re = rel_expression();

				        ((Logic_expressionContext)_localctx).nameLine =  ((Logic_expressionContext)_localctx).re.nameLine;
				        ((Logic_expressionContext)_localctx).lineNo =  ((Logic_expressionContext)_localctx).re.lineNo;
				        ((Logic_expressionContext)_localctx).returnType =  ((Logic_expressionContext)_localctx).re.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((Logic_expressionContext)_localctx).re.lineNo << ": logic_expression : rel_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(297);
				((Logic_expressionContext)_localctx).re1 = rel_expression();
				setState(298);
				((Logic_expressionContext)_localctx).LOGICOP = match(LOGICOP);
				setState(299);
				((Logic_expressionContext)_localctx).re2 = rel_expression();

				        ((Logic_expressionContext)_localctx).nameLine =  ((Logic_expressionContext)_localctx).re1.nameLine + ((Logic_expressionContext)_localctx).LOGICOP->getText() + ((Logic_expressionContext)_localctx).re2.nameLine;
				        ((Logic_expressionContext)_localctx).lineNo =  ((Logic_expressionContext)_localctx).LOGICOP->getLine();
				        ((Logic_expressionContext)_localctx).returnType =  type::INT;

				        ostringstream logStream;
				        logStream << "Line " << ((Logic_expressionContext)_localctx).LOGICOP->getLine() << ": logic_expression : rel_expression LOGICOP rel_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
	public static class Rel_expressionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Simple_expressionContext se;
		public Simple_expressionContext se1;
		public Token RELOP;
		public Simple_expressionContext se2;
		public List<Simple_expressionContext> simple_expression() {
			return getRuleContexts(Simple_expressionContext.class);
		}
		public Simple_expressionContext simple_expression(int i) {
			return getRuleContext(Simple_expressionContext.class,i);
		}
		public TerminalNode RELOP() { return getToken(C2105152Parser.RELOP, 0); }
		public Rel_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rel_expression; }
	}

	public final Rel_expressionContext rel_expression() throws RecognitionException {
		Rel_expressionContext _localctx = new Rel_expressionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_rel_expression);
		try {
			setState(312);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(304);
				((Rel_expressionContext)_localctx).se = simple_expression(0);

				        ((Rel_expressionContext)_localctx).nameLine =  ((Rel_expressionContext)_localctx).se.nameLine;
				        ((Rel_expressionContext)_localctx).lineNo =  ((Rel_expressionContext)_localctx).se.lineNo;
				        ((Rel_expressionContext)_localctx).returnType =  ((Rel_expressionContext)_localctx).se.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((Rel_expressionContext)_localctx).se.lineNo << ": rel_expression : simple_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(307);
				((Rel_expressionContext)_localctx).se1 = simple_expression(0);
				setState(308);
				((Rel_expressionContext)_localctx).RELOP = match(RELOP);
				setState(309);
				((Rel_expressionContext)_localctx).se2 = simple_expression(0);

				        ((Rel_expressionContext)_localctx).nameLine =  ((Rel_expressionContext)_localctx).se1.nameLine + ((Rel_expressionContext)_localctx).RELOP->getText() + ((Rel_expressionContext)_localctx).se2.nameLine;
				        ((Rel_expressionContext)_localctx).lineNo =  ((Rel_expressionContext)_localctx).RELOP->getLine();
				        ((Rel_expressionContext)_localctx).returnType =  type::INT;

				        ostringstream logStream;
				        logStream << "Line " << ((Rel_expressionContext)_localctx).RELOP->getLine() << ": rel_expression : simple_expression RELOP simple_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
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
	public static class Simple_expressionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Simple_expressionContext se;
		public TermContext t;
		public Token ADDOP;
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode ADDOP() { return getToken(C2105152Parser.ADDOP, 0); }
		public Simple_expressionContext simple_expression() {
			return getRuleContext(Simple_expressionContext.class,0);
		}
		public Simple_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simple_expression; }
	}

	public final Simple_expressionContext simple_expression() throws RecognitionException {
		return simple_expression(0);
	}

	private Simple_expressionContext simple_expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Simple_expressionContext _localctx = new Simple_expressionContext(_ctx, _parentState);
		Simple_expressionContext _prevctx = _localctx;
		int _startState = 34;
		enterRecursionRule(_localctx, 34, RULE_simple_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(315);
			((Simple_expressionContext)_localctx).t = term(0);

			        ((Simple_expressionContext)_localctx).nameLine =  ((Simple_expressionContext)_localctx).t.nameLine;
			        ((Simple_expressionContext)_localctx).lineNo =  ((Simple_expressionContext)_localctx).t.lineNo;
			        ((Simple_expressionContext)_localctx).returnType =  ((Simple_expressionContext)_localctx).t.returnType;

			        ostringstream logStream;
			        logStream << "Line " << ((Simple_expressionContext)_localctx).t.lineNo << ": simple_expression : term\n\n" << ((Simple_expressionContext)_localctx).t.nameLine << "\n";
			        writeToParserLog(logStream.str());
			    
			}
			_ctx.stop = _input.LT(-1);
			setState(325);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new Simple_expressionContext(_parentctx, _parentState);
					_localctx.se = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_simple_expression);
					setState(318);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(319);
					((Simple_expressionContext)_localctx).ADDOP = match(ADDOP);
					setState(320);
					((Simple_expressionContext)_localctx).t = term(0);

					                  ((Simple_expressionContext)_localctx).nameLine =  ((Simple_expressionContext)_localctx).se.nameLine + ((Simple_expressionContext)_localctx).ADDOP->getText() + ((Simple_expressionContext)_localctx).t.nameLine;
					                  ((Simple_expressionContext)_localctx).lineNo =  ((Simple_expressionContext)_localctx).se.lineNo;
					                  if(((Simple_expressionContext)_localctx).se.returnType == type::FLOAT || ((Simple_expressionContext)_localctx).t.returnType == type::FLOAT)
					                      ((Simple_expressionContext)_localctx).returnType =  type::FLOAT;
					                  else if(((Simple_expressionContext)_localctx).se.returnType == type::INT || ((Simple_expressionContext)_localctx).t.returnType == type::INT)
					                      ((Simple_expressionContext)_localctx).returnType =  type::INT;
					                  else
					                      ((Simple_expressionContext)_localctx).returnType =  type::NOT_FOUND;

					                  ostringstream logStream;
					                  logStream << "Line " << ((Simple_expressionContext)_localctx).t.lineNo << ": simple_expression : simple_expression ADDOP term\n\n" << _localctx.nameLine << "\n";
					                  writeToParserLog(logStream.str());
					              
					}
					} 
				}
				setState(327);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TermContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public TermContext t;
		public Unary_expressionContext ue;
		public Token MULOP;
		public Unary_expressionContext unary_expression() {
			return getRuleContext(Unary_expressionContext.class,0);
		}
		public TerminalNode MULOP() { return getToken(C2105152Parser.MULOP, 0); }
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
	}

	public final TermContext term() throws RecognitionException {
		return term(0);
	}

	private TermContext term(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TermContext _localctx = new TermContext(_ctx, _parentState);
		TermContext _prevctx = _localctx;
		int _startState = 36;
		enterRecursionRule(_localctx, 36, RULE_term, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(329);
			((TermContext)_localctx).ue = unary_expression();

			        ((TermContext)_localctx).nameLine =  ((TermContext)_localctx).ue.nameLine;
			        ((TermContext)_localctx).lineNo =  ((TermContext)_localctx).ue.lineNo;
			        ((TermContext)_localctx).returnType =  ((TermContext)_localctx).ue.returnType;

			        ostringstream logStream;
			        logStream << "Line " << ((TermContext)_localctx).ue.lineNo << ": term : unary_expression\n\n" << ((TermContext)_localctx).ue.nameLine << "\n";
			        writeToParserLog(logStream.str());
			    
			}
			_ctx.stop = _input.LT(-1);
			setState(339);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new TermContext(_parentctx, _parentState);
					_localctx.t = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_term);
					setState(332);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(333);
					((TermContext)_localctx).MULOP = match(MULOP);
					setState(334);
					((TermContext)_localctx).ue = unary_expression();

					                  ((TermContext)_localctx).nameLine =  ((TermContext)_localctx).t.nameLine + ((TermContext)_localctx).MULOP->getText() + ((TermContext)_localctx).ue.nameLine;
					                  ((TermContext)_localctx).lineNo =  ((TermContext)_localctx).MULOP->getLine();

					                  ostringstream logStream;
					                  logStream << "Line " << ((TermContext)_localctx).MULOP->getLine() << ": term : term MULOP unary_expression\n";

					                  if(((TermContext)_localctx).ue.returnType == type::VOID) {
					                      logError(((TermContext)_localctx).MULOP->getLine(), "Void function used in expression");
					                      ((TermContext)_localctx).returnType =  type::VOID;
					                  } else if(((TermContext)_localctx).MULOP->getText() == "%") {
					                      if(((TermContext)_localctx).t.returnType != type::INT || ((TermContext)_localctx).ue.returnType != type::INT) {
					                          logError(((TermContext)_localctx).MULOP->getLine(), "Non-Integer operand on modulus operator");
					                      } else if(((TermContext)_localctx).ue.nameLine == "0") {
					                          logError(((TermContext)_localctx).MULOP->getLine(), "Modulus by Zero");
					                      }
					                      ((TermContext)_localctx).returnType =  type::INT;
					                  } else if(((TermContext)_localctx).MULOP->getText() == "*" || ((TermContext)_localctx).MULOP->getText() == "/") {
					                      if(((TermContext)_localctx).t.returnType == type::INT && ((TermContext)_localctx).ue.returnType == type::INT) {
					                          ((TermContext)_localctx).returnType =  type::INT;
					                      } else if(((TermContext)_localctx).t.returnType == type::FLOAT || ((TermContext)_localctx).ue.returnType == type::FLOAT) {
					                          ((TermContext)_localctx).returnType =  type::FLOAT;
					                      } else {
					                          ((TermContext)_localctx).returnType =  type::NOT_FOUND;
					                      }
					                  } else {
					                      ((TermContext)_localctx).returnType =  type::NOT_FOUND;
					                  }

					                  logStream << _localctx.nameLine << "\n";
					                  writeToParserLog(logStream.str());
					              
					}
					} 
				}
				setState(341);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unary_expressionContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public Token ADDOP;
		public Unary_expressionContext u;
		public Token NOT;
		public FactorContext f;
		public TerminalNode ADDOP() { return getToken(C2105152Parser.ADDOP, 0); }
		public Unary_expressionContext unary_expression() {
			return getRuleContext(Unary_expressionContext.class,0);
		}
		public TerminalNode NOT() { return getToken(C2105152Parser.NOT, 0); }
		public FactorContext factor() {
			return getRuleContext(FactorContext.class,0);
		}
		public Unary_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unary_expression; }
	}

	public final Unary_expressionContext unary_expression() throws RecognitionException {
		Unary_expressionContext _localctx = new Unary_expressionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_unary_expression);
		try {
			setState(353);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ADDOP:
				enterOuterAlt(_localctx, 1);
				{
				setState(342);
				((Unary_expressionContext)_localctx).ADDOP = match(ADDOP);
				setState(343);
				((Unary_expressionContext)_localctx).u = unary_expression();

				        ((Unary_expressionContext)_localctx).nameLine =  ((Unary_expressionContext)_localctx).ADDOP->getText() + ((Unary_expressionContext)_localctx).u.nameLine;
				        ((Unary_expressionContext)_localctx).lineNo =  ((Unary_expressionContext)_localctx).ADDOP->getLine();
				        ((Unary_expressionContext)_localctx).returnType =  ((Unary_expressionContext)_localctx).u.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((Unary_expressionContext)_localctx).ADDOP->getLine() << ": unary_expression : ADDOP unary_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(346);
				((Unary_expressionContext)_localctx).NOT = match(NOT);
				setState(347);
				((Unary_expressionContext)_localctx).u = unary_expression();

				        ((Unary_expressionContext)_localctx).nameLine =  ((Unary_expressionContext)_localctx).NOT->getText() + ((Unary_expressionContext)_localctx).u.nameLine;
				        ((Unary_expressionContext)_localctx).lineNo =  ((Unary_expressionContext)_localctx).NOT->getLine();
				        ((Unary_expressionContext)_localctx).returnType =  ((Unary_expressionContext)_localctx).u.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((Unary_expressionContext)_localctx).NOT->getLine() << ": unary_expression : NOT unary_expression\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case LPAREN:
			case ID:
			case CONST_INT:
			case CONST_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(350);
				((Unary_expressionContext)_localctx).f = factor();

				        ((Unary_expressionContext)_localctx).nameLine =  ((Unary_expressionContext)_localctx).f.nameLine;
				        ((Unary_expressionContext)_localctx).lineNo =  ((Unary_expressionContext)_localctx).f.lineNo;
				        ((Unary_expressionContext)_localctx).returnType =  ((Unary_expressionContext)_localctx).f.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((Unary_expressionContext)_localctx).f.lineNo << ": unary_expression : factor\n\n" << ((Unary_expressionContext)_localctx).f.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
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
	public static class FactorContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public type returnType;
		public VariableContext v;
		public Token ID;
		public Argument_listContext a;
		public Token LPAREN;
		public ExpressionContext e;
		public Token CONST_INT;
		public Token CONST_FLOAT;
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C2105152Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(C2105152Parser.RPAREN, 0); }
		public Argument_listContext argument_list() {
			return getRuleContext(Argument_listContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CONST_INT() { return getToken(C2105152Parser.CONST_INT, 0); }
		public TerminalNode CONST_FLOAT() { return getToken(C2105152Parser.CONST_FLOAT, 0); }
		public TerminalNode INCOP() { return getToken(C2105152Parser.INCOP, 0); }
		public TerminalNode DECOP() { return getToken(C2105152Parser.DECOP, 0); }
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_factor);
		try {
			setState(381);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(355);
				((FactorContext)_localctx).v = variable();

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).v.nameLine;
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).v.lineNo;
				        ((FactorContext)_localctx).returnType =  ((FactorContext)_localctx).v.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).v.lineNo << ": factor : variable\n\n" << ((FactorContext)_localctx).v.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(358);
				((FactorContext)_localctx).ID = match(ID);
				setState(359);
				match(LPAREN);
				setState(360);
				((FactorContext)_localctx).a = argument_list();
				setState(361);
				match(RPAREN);

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).ID->getText() + "(" + ((FactorContext)_localctx).a.nameLine + ")";
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).ID->getLine();

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).ID->getLine() << ": factor : ID LPAREN argument_list RPAREN\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        SymbolInfo *symbolInfo = symbolTable.lookup(((FactorContext)_localctx).ID->getText());
				        if(symbolInfo == NULL || (symbolInfo->getType() != type::FUNCTION && symbolInfo->getType() != type::FUNCTION_DECLARATION)) {
				            // logError(((FactorContext)_localctx).ID->getLine(), "Undeclared function " + ((FactorContext)_localctx).ID->getText());
				            ((FactorContext)_localctx).returnType =  type::NOT_FOUND;
				        } else {
				            vector<type> paramTypes = symbolInfo->getParamTypes();
				            if(symbolInfo->getParamCount() != ((FactorContext)_localctx).a.argType.size()) {
				                // skiping argument count error to avoid extra error
				            } else {
				                for(size_t i = 0; i < ((FactorContext)_localctx).a.argType.size(); i++) {
				                    if(((FactorContext)_localctx).a.argType[i] == type::INT_ARRAY || ((FactorContext)_localctx).a.argType[i] == type::FLOAT_ARRAY) {
				                        logError(((FactorContext)_localctx).ID->getLine(), "Type mismatch, " + ((FactorContext)_localctx).a.nameLine + " is an array");
				                        break;
				                    } else if(paramTypes[i] != ((FactorContext)_localctx).a.argType[i]) {
				                        // skipping other type mismatches to avoid extra errors
				                    }
				                }
				            }
				            ((FactorContext)_localctx).returnType =  symbolInfo->getReturnType();
				        }
				    
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(364);
				((FactorContext)_localctx).LPAREN = match(LPAREN);
				setState(365);
				((FactorContext)_localctx).e = expression();
				setState(366);
				match(RPAREN);

				        ((FactorContext)_localctx).nameLine =  "(" + ((FactorContext)_localctx).e.nameLine + ")";
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).LPAREN->getLine();
				        ((FactorContext)_localctx).returnType =  ((FactorContext)_localctx).e.returnType;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).LPAREN->getLine() << ": factor : LPAREN expression RPAREN\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(369);
				((FactorContext)_localctx).CONST_INT = match(CONST_INT);

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).CONST_INT->getText();
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).CONST_INT->getLine();
				        ((FactorContext)_localctx).returnType =  type::INT;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).CONST_INT->getLine() << ": factor : CONST_INT\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(371);
				((FactorContext)_localctx).CONST_FLOAT = match(CONST_FLOAT);

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).CONST_FLOAT->getText();
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).CONST_FLOAT->getLine();
				        ((FactorContext)_localctx).returnType =  type::FLOAT;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).CONST_FLOAT->getLine() << ": factor : CONST_FLOAT\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(373);
				((FactorContext)_localctx).v = variable();
				setState(374);
				match(INCOP);

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).v.nameLine + "++";
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).v.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).v.lineNo << ": factor : variable INCOP\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        if (((FactorContext)_localctx).v.returnType == type::INT || ((FactorContext)_localctx).v.returnType == type::FLOAT) {
				            ((FactorContext)_localctx).returnType =  ((FactorContext)_localctx).v.returnType;
				        } else {
				            logError(((FactorContext)_localctx).v.lineNo, "Increment operator applied on non-numeric variable");
				            ((FactorContext)_localctx).returnType =  type::NOT_FOUND;
				        }
				    
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(377);
				((FactorContext)_localctx).v = variable();
				setState(378);
				match(DECOP);

				        ((FactorContext)_localctx).nameLine =  ((FactorContext)_localctx).v.nameLine + "--";
				        ((FactorContext)_localctx).lineNo =  ((FactorContext)_localctx).v.lineNo;

				        ostringstream logStream;
				        logStream << "Line " << ((FactorContext)_localctx).v.lineNo << ": factor : variable DECOP\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());

				        if (((FactorContext)_localctx).v.returnType == type::INT || ((FactorContext)_localctx).v.returnType == type::FLOAT) {
				            ((FactorContext)_localctx).returnType =  ((FactorContext)_localctx).v.returnType;
				        } else {
				            logError(((FactorContext)_localctx).v.lineNo, "Decrement operator applied on non-numeric variable");
				            ((FactorContext)_localctx).returnType =  type::NOT_FOUND;
				        }
				    
				}
				break;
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
	public static class Argument_listContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public vector<type> argType;
		public ArgumentsContext a;
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public Argument_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument_list; }
	}

	public final Argument_listContext argument_list() throws RecognitionException {
		Argument_listContext _localctx = new Argument_listContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_argument_list);
		try {
			setState(387);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
			case ADDOP:
			case NOT:
			case ID:
			case CONST_INT:
			case CONST_FLOAT:
				enterOuterAlt(_localctx, 1);
				{
				setState(383);
				((Argument_listContext)_localctx).a = arguments(0);

				        ((Argument_listContext)_localctx).nameLine =  ((Argument_listContext)_localctx).a.nameLine;
				        ((Argument_listContext)_localctx).lineNo =  ((Argument_listContext)_localctx).a.lineNo;
				        ((Argument_listContext)_localctx).argType =  ((Argument_listContext)_localctx).a.argType;

				        ostringstream logStream;
				        logStream << "Line " << ((Argument_listContext)_localctx).a.lineNo << ": argument_list : arguments\n\n" << _localctx.nameLine << "\n";
				        writeToParserLog(logStream.str());
				    
				}
				break;
			case RPAREN:
				enterOuterAlt(_localctx, 2);
				{

				        ((Argument_listContext)_localctx).nameLine =  "";
				        ((Argument_listContext)_localctx).lineNo =  0;
				        ((Argument_listContext)_localctx).argType =  vector<type>();

				        ostringstream logStream;
				        logStream << "Line 0: argument_list : \n\n\n";
				        writeToParserLog(logStream.str());
				    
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
	public static class ArgumentsContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public vector<type> argType;
		public ArgumentsContext a;
		public Logic_expressionContext le;
		public Logic_expressionContext logic_expression() {
			return getRuleContext(Logic_expressionContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(C2105152Parser.COMMA, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		return arguments(0);
	}

	private ArgumentsContext arguments(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, _parentState);
		ArgumentsContext _prevctx = _localctx;
		int _startState = 44;
		enterRecursionRule(_localctx, 44, RULE_arguments, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(390);
			((ArgumentsContext)_localctx).le = logic_expression();

			        ((ArgumentsContext)_localctx).nameLine =  ((ArgumentsContext)_localctx).le.nameLine;
			        ((ArgumentsContext)_localctx).lineNo =  ((ArgumentsContext)_localctx).le.lineNo;
			        ((ArgumentsContext)_localctx).argType =  vector<type>();
			        _localctx.argType.push_back(((ArgumentsContext)_localctx).le.returnType);

			        ostringstream logStream;
			        logStream << "Line " << ((ArgumentsContext)_localctx).le.lineNo << ": arguments : logic_expression\n\n" << _localctx.nameLine << "\n";
			        writeToParserLog(logStream.str());
			    
			}
			_ctx.stop = _input.LT(-1);
			setState(400);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ArgumentsContext(_parentctx, _parentState);
					_localctx.a = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_arguments);
					setState(393);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(394);
					match(COMMA);
					setState(395);
					((ArgumentsContext)_localctx).le = logic_expression();

					                  ((ArgumentsContext)_localctx).nameLine =  ((ArgumentsContext)_localctx).a.nameLine + "," + ((ArgumentsContext)_localctx).le.nameLine;
					                  ((ArgumentsContext)_localctx).lineNo =  ((ArgumentsContext)_localctx).le.lineNo;
					                  ((ArgumentsContext)_localctx).argType =  ((ArgumentsContext)_localctx).a.argType;
					                  _localctx.argType.push_back(((ArgumentsContext)_localctx).le.returnType);

					                  ostringstream logStream;
					                  logStream << "Line " << ((ArgumentsContext)_localctx).le.lineNo << ": arguments : arguments COMMA logic_expression\n\n" << _localctx.nameLine << "\n";
					                  writeToParserLog(logStream.str());
					              
					}
					} 
				}
				setState(402);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Goto_statementContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Token GOTO;
		public Token ID;
		public TerminalNode GOTO() { return getToken(C2105152Parser.GOTO, 0); }
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode SEMICOLON() { return getToken(C2105152Parser.SEMICOLON, 0); }
		public Goto_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_goto_statement; }
	}

	public final Goto_statementContext goto_statement() throws RecognitionException {
		Goto_statementContext _localctx = new Goto_statementContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_goto_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(403);
			((Goto_statementContext)_localctx).GOTO = match(GOTO);
			setState(404);
			((Goto_statementContext)_localctx).ID = match(ID);
			setState(405);
			match(SEMICOLON);

			            ((Goto_statementContext)_localctx).nameLine =  "goto " + ((Goto_statementContext)_localctx).ID->getText() + ";";
			            ((Goto_statementContext)_localctx).lineNo =  ((Goto_statementContext)_localctx).GOTO->getLine();
			            ostringstream logStream;
			            logStream << "Line " << _localctx.lineNo << ": goto_statement : GOTO ID SEMICOLON\n\n" << _localctx.nameLine << "\n";
			            writeToParserLog(logStream.str());

			            SymbolInfo* labelInfo = symbolTable.lookup(((Goto_statementContext)_localctx).ID->getText());
			            if (!labelInfo) {
			                logError(_localctx.lineNo, "no label declared named " + ((Goto_statementContext)_localctx).ID->getText());
			            }
			        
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
	public static class Label_statementContext extends ParserRuleContext {
		public string nameLine;
		public int lineNo;
		public Token ID;
		public TerminalNode ID() { return getToken(C2105152Parser.ID, 0); }
		public TerminalNode COLON() { return getToken(C2105152Parser.COLON, 0); }
		public Label_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_label_statement; }
	}

	public final Label_statementContext label_statement() throws RecognitionException {
		Label_statementContext _localctx = new Label_statementContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_label_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(408);
			((Label_statementContext)_localctx).ID = match(ID);
			setState(409);
			match(COLON);

			            ((Label_statementContext)_localctx).nameLine =  ((Label_statementContext)_localctx).ID->getText() + ":";
			            ((Label_statementContext)_localctx).lineNo =  ((Label_statementContext)_localctx).ID->getLine();
			            ostringstream logStream;
			            logStream << "Line " << _localctx.lineNo << ": label_statement : ID COLON\n\n" << _localctx.nameLine << "\n";
			            writeToParserLog(logStream.str());
			        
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 1:
			return program_sempred((ProgramContext)_localctx, predIndex);
		case 5:
			return parameter_list_sempred((Parameter_listContext)_localctx, predIndex);
		case 9:
			return declaration_list_sempred((Declaration_listContext)_localctx, predIndex);
		case 10:
			return statements_sempred((StatementsContext)_localctx, predIndex);
		case 17:
			return simple_expression_sempred((Simple_expressionContext)_localctx, predIndex);
		case 18:
			return term_sempred((TermContext)_localctx, predIndex);
		case 22:
			return arguments_sempred((ArgumentsContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean program_sempred(ProgramContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean parameter_list_sempred(Parameter_listContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 5);
		case 2:
			return precpred(_ctx, 4);
		}
		return true;
	}
	private boolean declaration_list_sempred(Declaration_listContext _localctx, int predIndex) {
		switch (predIndex) {
		case 3:
			return precpred(_ctx, 5);
		case 4:
			return precpred(_ctx, 4);
		}
		return true;
	}
	private boolean statements_sempred(StatementsContext _localctx, int predIndex) {
		switch (predIndex) {
		case 5:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean simple_expression_sempred(Simple_expressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 6:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean term_sempred(TermContext _localctx, int predIndex) {
		switch (predIndex) {
		case 7:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean arguments_sempred(ArgumentsContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001$\u019d\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001"+
		">\b\u0001\n\u0001\f\u0001A\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0003\u0002L\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"]\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004n\b\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005z\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005"+
		"\u0087\b\u0005\n\u0005\f\u0005\u008a\t\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u0095\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003"+
		"\b\u00a2\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0003\t\u00ae\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u00bb\b\t\n"+
		"\t\f\t\u00be\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0005\n\u00c8\b\n\n\n\f\n\u00cb\t\n\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0003\u000b\u0107\b\u000b\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0003\f\u010f\b\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u0119\b\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u0125\b\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u012f\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u0139"+
		"\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0144\b\u0011\n"+
		"\u0011\f\u0011\u0147\t\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0005"+
		"\u0012\u0152\b\u0012\n\u0012\f\u0012\u0155\t\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0162\b\u0013\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0003\u0014\u017e\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0003\u0015\u0184\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0005\u0016\u018f\b\u0016\n\u0016\f\u0016\u0192\t\u0016\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0000\u0007\u0002\n\u0012\u0014\"$,\u0019"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u001e \"$&(*,.0\u0000\u0000\u01b0\u00002\u0001\u0000\u0000\u0000"+
		"\u00025\u0001\u0000\u0000\u0000\u0004K\u0001\u0000\u0000\u0000\u0006\\"+
		"\u0001\u0000\u0000\u0000\bm\u0001\u0000\u0000\u0000\ny\u0001\u0000\u0000"+
		"\u0000\f\u0094\u0001\u0000\u0000\u0000\u000e\u0096\u0001\u0000\u0000\u0000"+
		"\u0010\u00a1\u0001\u0000\u0000\u0000\u0012\u00ad\u0001\u0000\u0000\u0000"+
		"\u0014\u00bf\u0001\u0000\u0000\u0000\u0016\u0106\u0001\u0000\u0000\u0000"+
		"\u0018\u010e\u0001\u0000\u0000\u0000\u001a\u0118\u0001\u0000\u0000\u0000"+
		"\u001c\u0124\u0001\u0000\u0000\u0000\u001e\u012e\u0001\u0000\u0000\u0000"+
		" \u0138\u0001\u0000\u0000\u0000\"\u013a\u0001\u0000\u0000\u0000$\u0148"+
		"\u0001\u0000\u0000\u0000&\u0161\u0001\u0000\u0000\u0000(\u017d\u0001\u0000"+
		"\u0000\u0000*\u0183\u0001\u0000\u0000\u0000,\u0185\u0001\u0000\u0000\u0000"+
		".\u0193\u0001\u0000\u0000\u00000\u0198\u0001\u0000\u0000\u000023\u0003"+
		"\u0002\u0001\u000034\u0006\u0000\uffff\uffff\u00004\u0001\u0001\u0000"+
		"\u0000\u000056\u0006\u0001\uffff\uffff\u000067\u0003\u0004\u0002\u0000"+
		"78\u0006\u0001\uffff\uffff\u00008?\u0001\u0000\u0000\u00009:\n\u0002\u0000"+
		"\u0000:;\u0003\u0004\u0002\u0000;<\u0006\u0001\uffff\uffff\u0000<>\u0001"+
		"\u0000\u0000\u0000=9\u0001\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000"+
		"?=\u0001\u0000\u0000\u0000?@\u0001\u0000\u0000\u0000@\u0003\u0001\u0000"+
		"\u0000\u0000A?\u0001\u0000\u0000\u0000BC\u0003\u000e\u0007\u0000CD\u0006"+
		"\u0002\uffff\uffff\u0000DL\u0001\u0000\u0000\u0000EF\u0003\u0006\u0003"+
		"\u0000FG\u0006\u0002\uffff\uffff\u0000GL\u0001\u0000\u0000\u0000HI\u0003"+
		"\b\u0004\u0000IJ\u0006\u0002\uffff\uffff\u0000JL\u0001\u0000\u0000\u0000"+
		"KB\u0001\u0000\u0000\u0000KE\u0001\u0000\u0000\u0000KH\u0001\u0000\u0000"+
		"\u0000L\u0005\u0001\u0000\u0000\u0000MN\u0003\u0010\b\u0000NO\u0005 \u0000"+
		"\u0000OP\u0005\u000e\u0000\u0000PQ\u0003\n\u0005\u0000QR\u0005\u000f\u0000"+
		"\u0000RS\u0005\u0014\u0000\u0000ST\u0006\u0003\uffff\uffff\u0000T]\u0001"+
		"\u0000\u0000\u0000UV\u0003\u0010\b\u0000VW\u0005 \u0000\u0000WX\u0005"+
		"\u000e\u0000\u0000XY\u0005\u000f\u0000\u0000YZ\u0005\u0014\u0000\u0000"+
		"Z[\u0006\u0003\uffff\uffff\u0000[]\u0001\u0000\u0000\u0000\\M\u0001\u0000"+
		"\u0000\u0000\\U\u0001\u0000\u0000\u0000]\u0007\u0001\u0000\u0000\u0000"+
		"^_\u0003\u0010\b\u0000_`\u0005 \u0000\u0000`a\u0005\u000e\u0000\u0000"+
		"ab\u0003\n\u0005\u0000bc\u0005\u000f\u0000\u0000cd\u0003\f\u0006\u0000"+
		"de\u0006\u0004\uffff\uffff\u0000en\u0001\u0000\u0000\u0000fg\u0003\u0010"+
		"\b\u0000gh\u0005 \u0000\u0000hi\u0005\u000e\u0000\u0000ij\u0005\u000f"+
		"\u0000\u0000jk\u0003\f\u0006\u0000kl\u0006\u0004\uffff\uffff\u0000ln\u0001"+
		"\u0000\u0000\u0000m^\u0001\u0000\u0000\u0000mf\u0001\u0000\u0000\u0000"+
		"n\t\u0001\u0000\u0000\u0000op\u0006\u0005\uffff\uffff\u0000pq\u0003\u0010"+
		"\b\u0000qr\u0005 \u0000\u0000rs\u0006\u0005\uffff\uffff\u0000sz\u0001"+
		"\u0000\u0000\u0000tu\u0003\u0010\b\u0000uv\u0006\u0005\uffff\uffff\u0000"+
		"vz\u0001\u0000\u0000\u0000wx\t\u0000\u0000\u0000xz\u0006\u0005\uffff\uffff"+
		"\u0000yo\u0001\u0000\u0000\u0000yt\u0001\u0000\u0000\u0000yw\u0001\u0000"+
		"\u0000\u0000z\u0088\u0001\u0000\u0000\u0000{|\n\u0005\u0000\u0000|}\u0005"+
		"\u0015\u0000\u0000}~\u0003\u0010\b\u0000~\u007f\u0005 \u0000\u0000\u007f"+
		"\u0080\u0006\u0005\uffff\uffff\u0000\u0080\u0087\u0001\u0000\u0000\u0000"+
		"\u0081\u0082\n\u0004\u0000\u0000\u0082\u0083\u0005\u0015\u0000\u0000\u0083"+
		"\u0084\u0003\u0010\b\u0000\u0084\u0085\u0006\u0005\uffff\uffff\u0000\u0085"+
		"\u0087\u0001\u0000\u0000\u0000\u0086{\u0001\u0000\u0000\u0000\u0086\u0081"+
		"\u0001\u0000\u0000\u0000\u0087\u008a\u0001\u0000\u0000\u0000\u0088\u0086"+
		"\u0001\u0000\u0000\u0000\u0088\u0089\u0001\u0000\u0000\u0000\u0089\u000b"+
		"\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008b\u008c"+
		"\u0006\u0006\uffff\uffff\u0000\u008c\u008d\u0005\u0010\u0000\u0000\u008d"+
		"\u008e\u0003\u0014\n\u0000\u008e\u008f\u0005\u0011\u0000\u0000\u008f\u0090"+
		"\u0006\u0006\uffff\uffff\u0000\u0090\u0095\u0001\u0000\u0000\u0000\u0091"+
		"\u0092\u0005\u0010\u0000\u0000\u0092\u0093\u0005\u0011\u0000\u0000\u0093"+
		"\u0095\u0006\u0006\uffff\uffff\u0000\u0094\u008b\u0001\u0000\u0000\u0000"+
		"\u0094\u0091\u0001\u0000\u0000\u0000\u0095\r\u0001\u0000\u0000\u0000\u0096"+
		"\u0097\u0003\u0010\b\u0000\u0097\u0098\u0003\u0012\t\u0000\u0098\u0099"+
		"\u0005\u0014\u0000\u0000\u0099\u009a\u0006\u0007\uffff\uffff\u0000\u009a"+
		"\u000f\u0001\u0000\u0000\u0000\u009b\u009c\u0005\u000b\u0000\u0000\u009c"+
		"\u00a2\u0006\b\uffff\uffff\u0000\u009d\u009e\u0005\f\u0000\u0000\u009e"+
		"\u00a2\u0006\b\uffff\uffff\u0000\u009f\u00a0\u0005\r\u0000\u0000\u00a0"+
		"\u00a2\u0006\b\uffff\uffff\u0000\u00a1\u009b\u0001\u0000\u0000\u0000\u00a1"+
		"\u009d\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000\u0000\u00a2"+
		"\u0011\u0001\u0000\u0000\u0000\u00a3\u00a4\u0006\t\uffff\uffff\u0000\u00a4"+
		"\u00a5\u0005 \u0000\u0000\u00a5\u00ae\u0006\t\uffff\uffff\u0000\u00a6"+
		"\u00a7\u0005 \u0000\u0000\u00a7\u00a8\u0005\u0012\u0000\u0000\u00a8\u00a9"+
		"\u0005!\u0000\u0000\u00a9\u00aa\u0005\u0013\u0000\u0000\u00aa\u00ae\u0006"+
		"\t\uffff\uffff\u0000\u00ab\u00ac\t\u0000\u0000\u0000\u00ac\u00ae\u0006"+
		"\t\uffff\uffff\u0000\u00ad\u00a3\u0001\u0000\u0000\u0000\u00ad\u00a6\u0001"+
		"\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ae\u00bc\u0001"+
		"\u0000\u0000\u0000\u00af\u00b0\n\u0005\u0000\u0000\u00b0\u00b1\u0005\u0015"+
		"\u0000\u0000\u00b1\u00b2\u0005 \u0000\u0000\u00b2\u00bb\u0006\t\uffff"+
		"\uffff\u0000\u00b3\u00b4\n\u0004\u0000\u0000\u00b4\u00b5\u0005\u0015\u0000"+
		"\u0000\u00b5\u00b6\u0005 \u0000\u0000\u00b6\u00b7\u0005\u0012\u0000\u0000"+
		"\u00b7\u00b8\u0005!\u0000\u0000\u00b8\u00b9\u0005\u0013\u0000\u0000\u00b9"+
		"\u00bb\u0006\t\uffff\uffff\u0000\u00ba\u00af\u0001\u0000\u0000\u0000\u00ba"+
		"\u00b3\u0001\u0000\u0000\u0000\u00bb\u00be\u0001\u0000\u0000\u0000\u00bc"+
		"\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd"+
		"\u0013\u0001\u0000\u0000\u0000\u00be\u00bc\u0001\u0000\u0000\u0000\u00bf"+
		"\u00c0\u0006\n\uffff\uffff\u0000\u00c0\u00c1\u0003\u0016\u000b\u0000\u00c1"+
		"\u00c2\u0006\n\uffff\uffff\u0000\u00c2\u00c9\u0001\u0000\u0000\u0000\u00c3"+
		"\u00c4\n\u0001\u0000\u0000\u00c4\u00c5\u0003\u0016\u000b\u0000\u00c5\u00c6"+
		"\u0006\n\uffff\uffff\u0000\u00c6\u00c8\u0001\u0000\u0000\u0000\u00c7\u00c3"+
		"\u0001\u0000\u0000\u0000\u00c8\u00cb\u0001\u0000\u0000\u0000\u00c9\u00c7"+
		"\u0001\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000\u0000\u00ca\u0015"+
		"\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cc\u00cd"+
		"\u0003\u000e\u0007\u0000\u00cd\u00ce\u0006\u000b\uffff\uffff\u0000\u00ce"+
		"\u0107\u0001\u0000\u0000\u0000\u00cf\u00d0\u0003\u0018\f\u0000\u00d0\u00d1"+
		"\u0006\u000b\uffff\uffff\u0000\u00d1\u0107\u0001\u0000\u0000\u0000\u00d2"+
		"\u00d3\u0003\f\u0006\u0000\u00d3\u00d4\u0006\u000b\uffff\uffff\u0000\u00d4"+
		"\u0107\u0001\u0000\u0000\u0000\u00d5\u00d6\u0005\u0007\u0000\u0000\u00d6"+
		"\u00d7\u0005\u000e\u0000\u0000\u00d7\u00d8\u0003\u0018\f\u0000\u00d8\u00d9"+
		"\u0003\u0018\f\u0000\u00d9\u00da\u0003\u001c\u000e\u0000\u00da\u00db\u0005"+
		"\u000f\u0000\u0000\u00db\u00dc\u0003\u0016\u000b\u0000\u00dc\u00dd\u0006"+
		"\u000b\uffff\uffff\u0000\u00dd\u0107\u0001\u0000\u0000\u0000\u00de\u00df"+
		"\u0005\u0005\u0000\u0000\u00df\u00e0\u0005\u000e\u0000\u0000\u00e0\u00e1"+
		"\u0003\u001c\u000e\u0000\u00e1\u00e2\u0005\u000f\u0000\u0000\u00e2\u00e3"+
		"\u0003\u0016\u000b\u0000\u00e3\u00e4\u0006\u000b\uffff\uffff\u0000\u00e4"+
		"\u0107\u0001\u0000\u0000\u0000\u00e5\u00e6\u0005\u0005\u0000\u0000\u00e6"+
		"\u00e7\u0005\u000e\u0000\u0000\u00e7\u00e8\u0003\u001c\u000e\u0000\u00e8"+
		"\u00e9\u0005\u000f\u0000\u0000\u00e9\u00ea\u0003\u0016\u000b\u0000\u00ea"+
		"\u00eb\u0005\u0006\u0000\u0000\u00eb\u00ec\u0003\u0016\u000b\u0000\u00ec"+
		"\u00ed\u0006\u000b\uffff\uffff\u0000\u00ed\u0107\u0001\u0000\u0000\u0000"+
		"\u00ee\u00ef\u0005\b\u0000\u0000\u00ef\u00f0\u0005\u000e\u0000\u0000\u00f0"+
		"\u00f1\u0003\u001c\u000e\u0000\u00f1\u00f2\u0005\u000f\u0000\u0000\u00f2"+
		"\u00f3\u0003\u0016\u000b\u0000\u00f3\u00f4\u0006\u000b\uffff\uffff\u0000"+
		"\u00f4\u0107\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005\t\u0000\u0000\u00f6"+
		"\u00f7\u0005\u000e\u0000\u0000\u00f7\u00f8\u0005 \u0000\u0000\u00f8\u00f9"+
		"\u0005\u000f\u0000\u0000\u00f9\u00fa\u0005\u0014\u0000\u0000\u00fa\u0107"+
		"\u0006\u000b\uffff\uffff\u0000\u00fb\u00fc\u0005\n\u0000\u0000\u00fc\u00fd"+
		"\u0003\u001c\u000e\u0000\u00fd\u00fe\u0005\u0014\u0000\u0000\u00fe\u00ff"+
		"\u0006\u000b\uffff\uffff\u0000\u00ff\u0107\u0001\u0000\u0000\u0000\u0100"+
		"\u0101\u00030\u0018\u0000\u0101\u0102\u0006\u000b\uffff\uffff\u0000\u0102"+
		"\u0107\u0001\u0000\u0000\u0000\u0103\u0104\u0003.\u0017\u0000\u0104\u0105"+
		"\u0006\u000b\uffff\uffff\u0000\u0105\u0107\u0001\u0000\u0000\u0000\u0106"+
		"\u00cc\u0001\u0000\u0000\u0000\u0106\u00cf\u0001\u0000\u0000\u0000\u0106"+
		"\u00d2\u0001\u0000\u0000\u0000\u0106\u00d5\u0001\u0000\u0000\u0000\u0106"+
		"\u00de\u0001\u0000\u0000\u0000\u0106\u00e5\u0001\u0000\u0000\u0000\u0106"+
		"\u00ee\u0001\u0000\u0000\u0000\u0106\u00f5\u0001\u0000\u0000\u0000\u0106"+
		"\u00fb\u0001\u0000\u0000\u0000\u0106\u0100\u0001\u0000\u0000\u0000\u0106"+
		"\u0103\u0001\u0000\u0000\u0000\u0107\u0017\u0001\u0000\u0000\u0000\u0108"+
		"\u0109\u0005\u0014\u0000\u0000\u0109\u010f\u0006\f\uffff\uffff\u0000\u010a"+
		"\u010b\u0003\u001c\u000e\u0000\u010b\u010c\u0005\u0014\u0000\u0000\u010c"+
		"\u010d\u0006\f\uffff\uffff\u0000\u010d\u010f\u0001\u0000\u0000\u0000\u010e"+
		"\u0108\u0001\u0000\u0000\u0000\u010e\u010a\u0001\u0000\u0000\u0000\u010f"+
		"\u0019\u0001\u0000\u0000\u0000\u0110\u0111\u0005 \u0000\u0000\u0111\u0119"+
		"\u0006\r\uffff\uffff\u0000\u0112\u0113\u0005 \u0000\u0000\u0113\u0114"+
		"\u0005\u0012\u0000\u0000\u0114\u0115\u0003\u001c\u000e\u0000\u0115\u0116"+
		"\u0005\u0013\u0000\u0000\u0116\u0117\u0006\r\uffff\uffff\u0000\u0117\u0119"+
		"\u0001\u0000\u0000\u0000\u0118\u0110\u0001\u0000\u0000\u0000\u0118\u0112"+
		"\u0001\u0000\u0000\u0000\u0119\u001b\u0001\u0000\u0000\u0000\u011a\u011b"+
		"\u0003\u001e\u000f\u0000\u011b\u011c\u0006\u000e\uffff\uffff\u0000\u011c"+
		"\u0125\u0001\u0000\u0000\u0000\u011d\u011e\u0003\u001a\r\u0000\u011e\u011f"+
		"\u0005\u001f\u0000\u0000\u011f\u0120\u0003\u001e\u000f\u0000\u0120\u0121"+
		"\u0006\u000e\uffff\uffff\u0000\u0121\u0125\u0001\u0000\u0000\u0000\u0122"+
		"\u0123\t\u0000\u0000\u0000\u0123\u0125\u0006\u000e\uffff\uffff\u0000\u0124"+
		"\u011a\u0001\u0000\u0000\u0000\u0124\u011d\u0001\u0000\u0000\u0000\u0124"+
		"\u0122\u0001\u0000\u0000\u0000\u0125\u001d\u0001\u0000\u0000\u0000\u0126"+
		"\u0127\u0003 \u0010\u0000\u0127\u0128\u0006\u000f\uffff\uffff\u0000\u0128"+
		"\u012f\u0001\u0000\u0000\u0000\u0129\u012a\u0003 \u0010\u0000\u012a\u012b"+
		"\u0005\u001e\u0000\u0000\u012b\u012c\u0003 \u0010\u0000\u012c\u012d\u0006"+
		"\u000f\uffff\uffff\u0000\u012d\u012f\u0001\u0000\u0000\u0000\u012e\u0126"+
		"\u0001\u0000\u0000\u0000\u012e\u0129\u0001\u0000\u0000\u0000\u012f\u001f"+
		"\u0001\u0000\u0000\u0000\u0130\u0131\u0003\"\u0011\u0000\u0131\u0132\u0006"+
		"\u0010\uffff\uffff\u0000\u0132\u0139\u0001\u0000\u0000\u0000\u0133\u0134"+
		"\u0003\"\u0011\u0000\u0134\u0135\u0005\u001d\u0000\u0000\u0135\u0136\u0003"+
		"\"\u0011\u0000\u0136\u0137\u0006\u0010\uffff\uffff\u0000\u0137\u0139\u0001"+
		"\u0000\u0000\u0000\u0138\u0130\u0001\u0000\u0000\u0000\u0138\u0133\u0001"+
		"\u0000\u0000\u0000\u0139!\u0001\u0000\u0000\u0000\u013a\u013b\u0006\u0011"+
		"\uffff\uffff\u0000\u013b\u013c\u0003$\u0012\u0000\u013c\u013d\u0006\u0011"+
		"\uffff\uffff\u0000\u013d\u0145\u0001\u0000\u0000\u0000\u013e\u013f\n\u0001"+
		"\u0000\u0000\u013f\u0140\u0005\u0018\u0000\u0000\u0140\u0141\u0003$\u0012"+
		"\u0000\u0141\u0142\u0006\u0011\uffff\uffff\u0000\u0142\u0144\u0001\u0000"+
		"\u0000\u0000\u0143\u013e\u0001\u0000\u0000\u0000\u0144\u0147\u0001\u0000"+
		"\u0000\u0000\u0145\u0143\u0001\u0000\u0000\u0000\u0145\u0146\u0001\u0000"+
		"\u0000\u0000\u0146#\u0001\u0000\u0000\u0000\u0147\u0145\u0001\u0000\u0000"+
		"\u0000\u0148\u0149\u0006\u0012\uffff\uffff\u0000\u0149\u014a\u0003&\u0013"+
		"\u0000\u014a\u014b\u0006\u0012\uffff\uffff\u0000\u014b\u0153\u0001\u0000"+
		"\u0000\u0000\u014c\u014d\n\u0001\u0000\u0000\u014d\u014e\u0005\u0019\u0000"+
		"\u0000\u014e\u014f\u0003&\u0013\u0000\u014f\u0150\u0006\u0012\uffff\uffff"+
		"\u0000\u0150\u0152\u0001\u0000\u0000\u0000\u0151\u014c\u0001\u0000\u0000"+
		"\u0000\u0152\u0155\u0001\u0000\u0000\u0000\u0153\u0151\u0001\u0000\u0000"+
		"\u0000\u0153\u0154\u0001\u0000\u0000\u0000\u0154%\u0001\u0000\u0000\u0000"+
		"\u0155\u0153\u0001\u0000\u0000\u0000\u0156\u0157\u0005\u0018\u0000\u0000"+
		"\u0157\u0158\u0003&\u0013\u0000\u0158\u0159\u0006\u0013\uffff\uffff\u0000"+
		"\u0159\u0162\u0001\u0000\u0000\u0000\u015a\u015b\u0005\u001c\u0000\u0000"+
		"\u015b\u015c\u0003&\u0013\u0000\u015c\u015d\u0006\u0013\uffff\uffff\u0000"+
		"\u015d\u0162\u0001\u0000\u0000\u0000\u015e\u015f\u0003(\u0014\u0000\u015f"+
		"\u0160\u0006\u0013\uffff\uffff\u0000\u0160\u0162\u0001\u0000\u0000\u0000"+
		"\u0161\u0156\u0001\u0000\u0000\u0000\u0161\u015a\u0001\u0000\u0000\u0000"+
		"\u0161\u015e\u0001\u0000\u0000\u0000\u0162\'\u0001\u0000\u0000\u0000\u0163"+
		"\u0164\u0003\u001a\r\u0000\u0164\u0165\u0006\u0014\uffff\uffff\u0000\u0165"+
		"\u017e\u0001\u0000\u0000\u0000\u0166\u0167\u0005 \u0000\u0000\u0167\u0168"+
		"\u0005\u000e\u0000\u0000\u0168\u0169\u0003*\u0015\u0000\u0169\u016a\u0005"+
		"\u000f\u0000\u0000\u016a\u016b\u0006\u0014\uffff\uffff\u0000\u016b\u017e"+
		"\u0001\u0000\u0000\u0000\u016c\u016d\u0005\u000e\u0000\u0000\u016d\u016e"+
		"\u0003\u001c\u000e\u0000\u016e\u016f\u0005\u000f\u0000\u0000\u016f\u0170"+
		"\u0006\u0014\uffff\uffff\u0000\u0170\u017e\u0001\u0000\u0000\u0000\u0171"+
		"\u0172\u0005!\u0000\u0000\u0172\u017e\u0006\u0014\uffff\uffff\u0000\u0173"+
		"\u0174\u0005\"\u0000\u0000\u0174\u017e\u0006\u0014\uffff\uffff\u0000\u0175"+
		"\u0176\u0003\u001a\r\u0000\u0176\u0177\u0005\u001a\u0000\u0000\u0177\u0178"+
		"\u0006\u0014\uffff\uffff\u0000\u0178\u017e\u0001\u0000\u0000\u0000\u0179"+
		"\u017a\u0003\u001a\r\u0000\u017a\u017b\u0005\u001b\u0000\u0000\u017b\u017c"+
		"\u0006\u0014\uffff\uffff\u0000\u017c\u017e\u0001\u0000\u0000\u0000\u017d"+
		"\u0163\u0001\u0000\u0000\u0000\u017d\u0166\u0001\u0000\u0000\u0000\u017d"+
		"\u016c\u0001\u0000\u0000\u0000\u017d\u0171\u0001\u0000\u0000\u0000\u017d"+
		"\u0173\u0001\u0000\u0000\u0000\u017d\u0175\u0001\u0000\u0000\u0000\u017d"+
		"\u0179\u0001\u0000\u0000\u0000\u017e)\u0001\u0000\u0000\u0000\u017f\u0180"+
		"\u0003,\u0016\u0000\u0180\u0181\u0006\u0015\uffff\uffff\u0000\u0181\u0184"+
		"\u0001\u0000\u0000\u0000\u0182\u0184\u0006\u0015\uffff\uffff\u0000\u0183"+
		"\u017f\u0001\u0000\u0000\u0000\u0183\u0182\u0001\u0000\u0000\u0000\u0184"+
		"+\u0001\u0000\u0000\u0000\u0185\u0186\u0006\u0016\uffff\uffff\u0000\u0186"+
		"\u0187\u0003\u001e\u000f\u0000\u0187\u0188\u0006\u0016\uffff\uffff\u0000"+
		"\u0188\u0190\u0001\u0000\u0000\u0000\u0189\u018a\n\u0002\u0000\u0000\u018a"+
		"\u018b\u0005\u0015\u0000\u0000\u018b\u018c\u0003\u001e\u000f\u0000\u018c"+
		"\u018d\u0006\u0016\uffff\uffff\u0000\u018d\u018f\u0001\u0000\u0000\u0000"+
		"\u018e\u0189\u0001\u0000\u0000\u0000\u018f\u0192\u0001\u0000\u0000\u0000"+
		"\u0190\u018e\u0001\u0000\u0000\u0000\u0190\u0191\u0001\u0000\u0000\u0000"+
		"\u0191-\u0001\u0000\u0000\u0000\u0192\u0190\u0001\u0000\u0000\u0000\u0193"+
		"\u0194\u0005\u0017\u0000\u0000\u0194\u0195\u0005 \u0000\u0000\u0195\u0196"+
		"\u0005\u0014\u0000\u0000\u0196\u0197\u0006\u0017\uffff\uffff\u0000\u0197"+
		"/\u0001\u0000\u0000\u0000\u0198\u0199\u0005 \u0000\u0000\u0199\u019a\u0005"+
		"\u0016\u0000\u0000\u019a\u019b\u0006\u0018\uffff\uffff\u0000\u019b1\u0001"+
		"\u0000\u0000\u0000\u0019?K\\my\u0086\u0088\u0094\u00a1\u00ad\u00ba\u00bc"+
		"\u00c9\u0106\u010e\u0118\u0124\u012e\u0138\u0145\u0153\u0161\u017d\u0183"+
		"\u0190";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}