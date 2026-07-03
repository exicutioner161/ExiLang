package lexer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Lexer {
    private static final Map<String, Token.Type> KEYWORDS = createKeywords();
    private final String source;
    private final List<Token> tokens = new ArrayList<>();
    private int start;
    private int current;
    private int line = 1;
    private int column = 1;
    private int tokenLine = 1;
    private int tokenColumn = 1;

    public Lexer(String source) { this.source = source == null ? "" : source; }

    private static Map<String, Token.Type> createKeywords() {
        Map<String, Token.Type> keywords = new HashMap<>();
        keywords.put("let", Token.Type.LET);
        keywords.put("if", Token.Type.IF);
        keywords.put("else", Token.Type.ELSE);
        keywords.put("while", Token.Type.WHILE);
        keywords.put("for", Token.Type.FOR);
        keywords.put("return", Token.Type.RETURN);
        keywords.put("true", Token.Type.TRUE);
        keywords.put("false", Token.Type.FALSE);
        keywords.put("null", Token.Type.NULL);
        return keywords;
    }

    private void addToken(Token.Type type) { addToken(type, null); }

    private void addToken(Token.Type type, Object literal) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, literal, tokenLine, tokenColumn));
    }

    private char advance() {
        char c = source.charAt(current++);
        column++;
        return c;
    }
}