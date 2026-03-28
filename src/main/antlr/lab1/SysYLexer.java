// Generated from ./src/main/antlr/lab1/SysYLexer.g4 by ANTLR 4.9.1

package lab1;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class SysYLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.9.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CONST=1, INT=2, VOID=3, IF=4, ELSE=5, WHILE=6, BREAK=7, CONTINUE=8, RETURN=9, 
		PLUS=10, MINUS=11, MUL=12, DIV=13, MOD=14, ASSIGN=15, EQ=16, NEQ=17, LT=18, 
		GT=19, LE=20, GE=21, NOT=22, AND=23, OR=24, L_PAREN=25, R_PAREN=26, L_BRACE=27, 
		R_BRACE=28, L_BRACKT=29, R_BRACKT=30, COMMA=31, SEMICOLON=32, IDENT=33, 
		DECIMAL_CONST=34, OCTONARY_CONST=35, HEX_CONST=36, WS=37, LINE_COMMENT=38, 
		MULTILINE_COMMENT=39;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"CONST", "INT", "VOID", "IF", "ELSE", "WHILE", "BREAK", "CONTINUE", "RETURN", 
			"PLUS", "MINUS", "MUL", "DIV", "MOD", "ASSIGN", "EQ", "NEQ", "LT", "GT", 
			"LE", "GE", "NOT", "AND", "OR", "L_PAREN", "R_PAREN", "L_BRACE", "R_BRACE", 
			"L_BRACKT", "R_BRACKT", "COMMA", "SEMICOLON", "IDENT", "DECIMAL_CONST", 
			"OCTONARY_CONST", "HEX_CONST", "WS", "LINE_COMMENT", "MULTILINE_COMMENT", 
			"LETTER", "DIGIT", "WORD", "NONZERO", "OCT_DIGIT", "HEX_DIGIT", "HEX_PREFIX"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'const'", "'int'", "'void'", "'if'", "'else'", "'while'", "'break'", 
			"'continue'", "'return'", "'+'", "'-'", "'*'", "'/'", "'%'", "'='", "'=='", 
			"'!='", "'<'", "'>'", "'<='", "'>='", "'!'", "'&&'", "'||'", "'('", "')'", 
			"'{'", "'}'", "'['", "']'", "','", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CONST", "INT", "VOID", "IF", "ELSE", "WHILE", "BREAK", "CONTINUE", 
			"RETURN", "PLUS", "MINUS", "MUL", "DIV", "MOD", "ASSIGN", "EQ", "NEQ", 
			"LT", "GT", "LE", "GE", "NOT", "AND", "OR", "L_PAREN", "R_PAREN", "L_BRACE", 
			"R_BRACE", "L_BRACKT", "R_BRACKT", "COMMA", "SEMICOLON", "IDENT", "DECIMAL_CONST", 
			"OCTONARY_CONST", "HEX_CONST", "WS", "LINE_COMMENT", "MULTILINE_COMMENT"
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


	public SysYLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "SysYLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2)\u011a\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4"+
		",\t,\4-\t-\4.\t.\4/\t/\3\2\3\2\3\2\3\2\3\2\3\2\3\3\3\3\3\3\3\3\3\4\3\4"+
		"\3\4\3\4\3\4\3\5\3\5\3\5\3\6\3\6\3\6\3\6\3\6\3\7\3\7\3\7\3\7\3\7\3\7\3"+
		"\b\3\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\n\3\n\3\n"+
		"\3\n\3\n\3\n\3\n\3\13\3\13\3\f\3\f\3\r\3\r\3\16\3\16\3\17\3\17\3\20\3"+
		"\20\3\21\3\21\3\21\3\22\3\22\3\22\3\23\3\23\3\24\3\24\3\25\3\25\3\25\3"+
		"\26\3\26\3\26\3\27\3\27\3\30\3\30\3\30\3\31\3\31\3\31\3\32\3\32\3\33\3"+
		"\33\3\34\3\34\3\35\3\35\3\36\3\36\3\37\3\37\3 \3 \3!\3!\3\"\3\"\5\"\u00c9"+
		"\n\"\3\"\7\"\u00cc\n\"\f\"\16\"\u00cf\13\"\3#\3#\3#\7#\u00d4\n#\f#\16"+
		"#\u00d7\13#\5#\u00d9\n#\3$\3$\6$\u00dd\n$\r$\16$\u00de\3%\3%\3%\6%\u00e4"+
		"\n%\r%\16%\u00e5\3&\6&\u00e9\n&\r&\16&\u00ea\3&\3&\3\'\3\'\3\'\3\'\7\'"+
		"\u00f3\n\'\f\'\16\'\u00f6\13\'\3\'\3\'\3\'\3\'\3(\3(\3(\3(\7(\u0100\n"+
		"(\f(\16(\u0103\13(\3(\3(\3(\3(\3(\3)\3)\3*\3*\3+\3+\3+\5+\u0111\n+\3,"+
		"\3,\3-\3-\3.\3.\3/\3/\4\u00f4\u0101\2\60\3\3\5\4\7\5\t\6\13\7\r\b\17\t"+
		"\21\n\23\13\25\f\27\r\31\16\33\17\35\20\37\21!\22#\23%\24\'\25)\26+\27"+
		"-\30/\31\61\32\63\33\65\34\67\359\36;\37= ?!A\"C#E$G%I&K\'M(O)Q\2S\2U"+
		"\2W\2Y\2[\2]\2\3\2\t\5\2\13\f\17\17\"\"\4\2C\\c|\3\2\62;\3\2\63;\3\2\62"+
		"9\5\2\62;CHch\4\2ZZzz\2\u011d\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2\2\2\2\t"+
		"\3\2\2\2\2\13\3\2\2\2\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2"+
		"\2\2\25\3\2\2\2\2\27\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2"+
		"\37\3\2\2\2\2!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\2"+
		"+\3\2\2\2\2-\3\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\2\65\3\2\2\2"+
		"\2\67\3\2\2\2\29\3\2\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2\2A\3\2\2\2\2"+
		"C\3\2\2\2\2E\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M\3\2\2\2\2O\3"+
		"\2\2\2\3_\3\2\2\2\5e\3\2\2\2\7i\3\2\2\2\tn\3\2\2\2\13q\3\2\2\2\rv\3\2"+
		"\2\2\17|\3\2\2\2\21\u0082\3\2\2\2\23\u008b\3\2\2\2\25\u0092\3\2\2\2\27"+
		"\u0094\3\2\2\2\31\u0096\3\2\2\2\33\u0098\3\2\2\2\35\u009a\3\2\2\2\37\u009c"+
		"\3\2\2\2!\u009e\3\2\2\2#\u00a1\3\2\2\2%\u00a4\3\2\2\2\'\u00a6\3\2\2\2"+
		")\u00a8\3\2\2\2+\u00ab\3\2\2\2-\u00ae\3\2\2\2/\u00b0\3\2\2\2\61\u00b3"+
		"\3\2\2\2\63\u00b6\3\2\2\2\65\u00b8\3\2\2\2\67\u00ba\3\2\2\29\u00bc\3\2"+
		"\2\2;\u00be\3\2\2\2=\u00c0\3\2\2\2?\u00c2\3\2\2\2A\u00c4\3\2\2\2C\u00c8"+
		"\3\2\2\2E\u00d8\3\2\2\2G\u00da\3\2\2\2I\u00e0\3\2\2\2K\u00e8\3\2\2\2M"+
		"\u00ee\3\2\2\2O\u00fb\3\2\2\2Q\u0109\3\2\2\2S\u010b\3\2\2\2U\u0110\3\2"+
		"\2\2W\u0112\3\2\2\2Y\u0114\3\2\2\2[\u0116\3\2\2\2]\u0118\3\2\2\2_`\7e"+
		"\2\2`a\7q\2\2ab\7p\2\2bc\7u\2\2cd\7v\2\2d\4\3\2\2\2ef\7k\2\2fg\7p\2\2"+
		"gh\7v\2\2h\6\3\2\2\2ij\7x\2\2jk\7q\2\2kl\7k\2\2lm\7f\2\2m\b\3\2\2\2no"+
		"\7k\2\2op\7h\2\2p\n\3\2\2\2qr\7g\2\2rs\7n\2\2st\7u\2\2tu\7g\2\2u\f\3\2"+
		"\2\2vw\7y\2\2wx\7j\2\2xy\7k\2\2yz\7n\2\2z{\7g\2\2{\16\3\2\2\2|}\7d\2\2"+
		"}~\7t\2\2~\177\7g\2\2\177\u0080\7c\2\2\u0080\u0081\7m\2\2\u0081\20\3\2"+
		"\2\2\u0082\u0083\7e\2\2\u0083\u0084\7q\2\2\u0084\u0085\7p\2\2\u0085\u0086"+
		"\7v\2\2\u0086\u0087\7k\2\2\u0087\u0088\7p\2\2\u0088\u0089\7w\2\2\u0089"+
		"\u008a\7g\2\2\u008a\22\3\2\2\2\u008b\u008c\7t\2\2\u008c\u008d\7g\2\2\u008d"+
		"\u008e\7v\2\2\u008e\u008f\7w\2\2\u008f\u0090\7t\2\2\u0090\u0091\7p\2\2"+
		"\u0091\24\3\2\2\2\u0092\u0093\7-\2\2\u0093\26\3\2\2\2\u0094\u0095\7/\2"+
		"\2\u0095\30\3\2\2\2\u0096\u0097\7,\2\2\u0097\32\3\2\2\2\u0098\u0099\7"+
		"\61\2\2\u0099\34\3\2\2\2\u009a\u009b\7\'\2\2\u009b\36\3\2\2\2\u009c\u009d"+
		"\7?\2\2\u009d \3\2\2\2\u009e\u009f\7?\2\2\u009f\u00a0\7?\2\2\u00a0\"\3"+
		"\2\2\2\u00a1\u00a2\7#\2\2\u00a2\u00a3\7?\2\2\u00a3$\3\2\2\2\u00a4\u00a5"+
		"\7>\2\2\u00a5&\3\2\2\2\u00a6\u00a7\7@\2\2\u00a7(\3\2\2\2\u00a8\u00a9\7"+
		">\2\2\u00a9\u00aa\7?\2\2\u00aa*\3\2\2\2\u00ab\u00ac\7@\2\2\u00ac\u00ad"+
		"\7?\2\2\u00ad,\3\2\2\2\u00ae\u00af\7#\2\2\u00af.\3\2\2\2\u00b0\u00b1\7"+
		"(\2\2\u00b1\u00b2\7(\2\2\u00b2\60\3\2\2\2\u00b3\u00b4\7~\2\2\u00b4\u00b5"+
		"\7~\2\2\u00b5\62\3\2\2\2\u00b6\u00b7\7*\2\2\u00b7\64\3\2\2\2\u00b8\u00b9"+
		"\7+\2\2\u00b9\66\3\2\2\2\u00ba\u00bb\7}\2\2\u00bb8\3\2\2\2\u00bc\u00bd"+
		"\7\177\2\2\u00bd:\3\2\2\2\u00be\u00bf\7]\2\2\u00bf<\3\2\2\2\u00c0\u00c1"+
		"\7_\2\2\u00c1>\3\2\2\2\u00c2\u00c3\7.\2\2\u00c3@\3\2\2\2\u00c4\u00c5\7"+
		"=\2\2\u00c5B\3\2\2\2\u00c6\u00c9\7a\2\2\u00c7\u00c9\5Q)\2\u00c8\u00c6"+
		"\3\2\2\2\u00c8\u00c7\3\2\2\2\u00c9\u00cd\3\2\2\2\u00ca\u00cc\5U+\2\u00cb"+
		"\u00ca\3\2\2\2\u00cc\u00cf\3\2\2\2\u00cd\u00cb\3\2\2\2\u00cd\u00ce\3\2"+
		"\2\2\u00ceD\3\2\2\2\u00cf\u00cd\3\2\2\2\u00d0\u00d9\7\62\2\2\u00d1\u00d5"+
		"\5W,\2\u00d2\u00d4\5S*\2\u00d3\u00d2\3\2\2\2\u00d4\u00d7\3\2\2\2\u00d5"+
		"\u00d3\3\2\2\2\u00d5\u00d6\3\2\2\2\u00d6\u00d9\3\2\2\2\u00d7\u00d5\3\2"+
		"\2\2\u00d8\u00d0\3\2\2\2\u00d8\u00d1\3\2\2\2\u00d9F\3\2\2\2\u00da\u00dc"+
		"\7\62\2\2\u00db\u00dd\5Y-\2\u00dc\u00db\3\2\2\2\u00dd\u00de\3\2\2\2\u00de"+
		"\u00dc\3\2\2\2\u00de\u00df\3\2\2\2\u00dfH\3\2\2\2\u00e0\u00e1\7\62\2\2"+
		"\u00e1\u00e3\5]/\2\u00e2\u00e4\5[.\2\u00e3\u00e2\3\2\2\2\u00e4\u00e5\3"+
		"\2\2\2\u00e5\u00e3\3\2\2\2\u00e5\u00e6\3\2\2\2\u00e6J\3\2\2\2\u00e7\u00e9"+
		"\t\2\2\2\u00e8\u00e7\3\2\2\2\u00e9\u00ea\3\2\2\2\u00ea\u00e8\3\2\2\2\u00ea"+
		"\u00eb\3\2\2\2\u00eb\u00ec\3\2\2\2\u00ec\u00ed\b&\2\2\u00edL\3\2\2\2\u00ee"+
		"\u00ef\7\61\2\2\u00ef\u00f0\7\61\2\2\u00f0\u00f4\3\2\2\2\u00f1\u00f3\13"+
		"\2\2\2\u00f2\u00f1\3\2\2\2\u00f3\u00f6\3\2\2\2\u00f4\u00f5\3\2\2\2\u00f4"+
		"\u00f2\3\2\2\2\u00f5\u00f7\3\2\2\2\u00f6\u00f4\3\2\2\2\u00f7\u00f8\7\f"+
		"\2\2\u00f8\u00f9\3\2\2\2\u00f9\u00fa\b\'\2\2\u00faN\3\2\2\2\u00fb\u00fc"+
		"\7\61\2\2\u00fc\u00fd\7,\2\2\u00fd\u0101\3\2\2\2\u00fe\u0100\13\2\2\2"+
		"\u00ff\u00fe\3\2\2\2\u0100\u0103\3\2\2\2\u0101\u0102\3\2\2\2\u0101\u00ff"+
		"\3\2\2\2\u0102\u0104\3\2\2\2\u0103\u0101\3\2\2\2\u0104\u0105\7,\2\2\u0105"+
		"\u0106\7\61\2\2\u0106\u0107\3\2\2\2\u0107\u0108\b(\2\2\u0108P\3\2\2\2"+
		"\u0109\u010a\t\3\2\2\u010aR\3\2\2\2\u010b\u010c\t\4\2\2\u010cT\3\2\2\2"+
		"\u010d\u0111\7a\2\2\u010e\u0111\5Q)\2\u010f\u0111\5S*\2\u0110\u010d\3"+
		"\2\2\2\u0110\u010e\3\2\2\2\u0110\u010f\3\2\2\2\u0111V\3\2\2\2\u0112\u0113"+
		"\t\5\2\2\u0113X\3\2\2\2\u0114\u0115\t\6\2\2\u0115Z\3\2\2\2\u0116\u0117"+
		"\t\7\2\2\u0117\\\3\2\2\2\u0118\u0119\t\b\2\2\u0119^\3\2\2\2\r\2\u00c8"+
		"\u00cd\u00d5\u00d8\u00de\u00e5\u00ea\u00f4\u0101\u0110\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}