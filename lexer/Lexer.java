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

    private boolean match(char expected) {
        if (isAtEnd() || source.charAt(current) != expected) {
            return false;
        }
        current++;
        column++;
        return true;
    }

    private char peek() {
        if (isAtEnd()) {
            return '\0';
        }
        return source.charAt(current);
    }

    private char peekNext() {
        if (current + 1 >= source.length()) {
            return '\0';
        }
        return source.charAt(current + 1);
    }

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
            if (isDigit(c)) {
                number();
            } else if (isAlpha(c)) {
                identifier();
            } else {
                throw error("Unexpected character '" + c + "'.");
            }
        }
        }
    }

    private void handleBang() { addToken(match('=') ? Token.Type.BANG_EQUAL : Token.Type.BANG); }

    private void handleEqual() { addToken(match('=') ? Token.Type.EQUAL_EQUAL : Token.Type.EQUAL); }

    private void handleLess() { addToken(match('=') ? Token.Type.LESS_EQUAL : Token.Type.LESS); }

    private void handleGreater() { addToken(match('=') ? Token.Type.GREATER_EQUAL : Token.Type.GREATER); }

    private void handleAnd() {
        if (match('&')) {
            addToken(Token.Type.AND_AND);
            return;
        }
        throw error("Unexpected '&'; use '&&' for logical and.");
    }

    private void handleOr() {
        if (match('|')) {
            addToken(Token.Type.OR_OR);
            return;
        }
        throw error("Unexpected '|'; use '||' for logical or.");
    }

    private void handleSlash() {
        if (match('/')) {
            while (peek() != '\n' && !isAtEnd()) {
                advance();
            }
            return;
        }
        if (match('*')) {
            blockComment();
            return;
        }
        addToken(Token.Type.SLASH);
    }

    private void handleWhitespace() {}

    private void handleNewline() {
        line++;
        column = 1;
    }

    private void blockComment() {
        while (!isAtEnd()) {
            if (peek() == '*' && peekNext() == '/') {
                advance();
                advance();
                return;
            }
            if (peek() == '\n') {
                advance();
                line++;
                column = 1;
            } else {
                advance();
            }
        }
        throw error("Unterminated block comment.");
    }

    private void identifier() {
        while (isAlphaNumeric(peek())) {
            advance();
        }
        String text = source.substring(start, current);
        Token.Type type = KEYWORDS.getOrDefault(text, Token.Type.IDENTIFIER);
        switch (type) {
        case TRUE -> addToken(type, Boolean.TRUE);
        case FALSE -> addToken(type, Boolean.FALSE);
        case NULL -> addToken(type, null);
        default -> addToken(type);
        }
    }

    private void number() {
        while (isDigit(peek())) {
            advance();
        }
        boolean isDouble = false;
        if (peek() == '.' && isDigit(peekNext())) {
            isDouble = true;
            advance();
            while (isDigit(peek())) {
                advance();
            }
        }
        addToken(Token.Type.NUMBER, isDouble ? Double.parseDouble(source.substring(start, current))
                : Long.parseLong(source.substring(start, current)));
    }

    private void string() {
        while (peek() != '"' && !isAtEnd()) {
            switch (peek()) {
            case '\n' -> {
                advance();
                line++;
                column = 1;
            }
            case '\\' -> {
                advance();
                if (isAtEnd()) {
                    break;
                }
                advance();
            }
            default -> advance();
            }
        }
        if (isAtEnd()) {
            throw error("Unterminated string literal.");
        }
        advance();
        String raw = source.substring(start + 1, current - 1);
        addToken(Token.Type.STRING, unescape(raw));
    }

    private String unescape(String raw) {
        StringBuilder builder = new StringBuilder(raw.length());
        int i = 0;
        while (i < raw.length()) {
            char c = raw.charAt(i++);
            if (c == '\\' && i < raw.length()) {
                char next = raw.charAt(i++);
                switch (next) {
                case 'n' -> builder.append('\n');
                case 'r' -> builder.append('\r');
                case 't' -> builder.append('\t');
                case '"' -> builder.append('"');
                case '\\' -> builder.append('\\');
                default -> builder.append(next);
                }
            } else {
                builder.append(c);
            }
        }
        return builder.toString();
    }

    private boolean isAtEnd() { return current >= source.length(); }

    private static boolean isDigit(char c) { return c >= '0' && c <= '9'; }

    private static boolean isAlpha(char c) { return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_'; }

    private static boolean isAlphaNumeric(char c) { return isAlpha(c) || isDigit(c); }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException("[line " + tokenLine + ", column " + tokenColumn + "] " + message);
    }
}