package lexer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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

    private boolean isAtEnd() { return current >= source.length(); }

    public static List<Token> lex(String source) { return new Lexer(source).scanTokens(); }

    public static List<Token> lex(Path path) throws IOException { return lex(Files.readString(path)); }

    public List<Token> scanTokens() {
        while (!isAtEnd()) {
            start = current;
            tokenLine = line;
            tokenColumn = column;
            scanToken();
        }
        tokens.add(new Token(Token.Type.EOF, "", null, line, column));
        return List.copyOf(tokens);
    }

    private void scanToken() {
        char c = advance();
        switch (c) {
        case '(' -> addToken(Token.Type.LPAREN);
        case ')' -> addToken(Token.Type.RPAREN);
        case '{' -> addToken(Token.Type.LBRACE);
        case '}' -> addToken(Token.Type.RBRACE);
        case '[' -> addToken(Token.Type.LBRACKET);
        case ']' -> addToken(Token.Type.RBRACKET);
        case ',' -> addToken(Token.Type.COMMA);
        case '.' -> addToken(Token.Type.DOT);
        case ';' -> addToken(Token.Type.SEMICOLON);
        case ':' -> addToken(Token.Type.COLON);
        case '?' -> addToken(Token.Type.QUESTION);
        case '+' -> addToken(Token.Type.PLUS);
        case '-' -> addToken(Token.Type.MINUS);
        case '*' -> addToken(Token.Type.STAR);
        case '%' -> addToken(Token.Type.PERCENT);
        case '!' -> handleBang();
        case '=' -> handleEqual();
        case '<' -> handleLess();
        case '>' -> handleGreater();
        case '&' -> handleAnd();
        case '|' -> handleOr();
        case '/' -> handleSlash();
        case ' ', '\r', '\t' -> handleWhitespace();
        case '\n' -> handleNewline();
        case '"' -> string();
        default -> {
        }
        }
    }

    private void handleBang() {}

    private void handleEqual() {}

    private void handleLess() {}

    private void handleGreater() {}

    private void handleAnd() {}

    private void handleOr() {}

    private void handleSlash() {}

    private void handleWhitespace() {}

    private void handleNewline() {}

    private void string() {}
}