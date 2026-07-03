package lexer;

public record Token(Type type, String lexeme, Object literal, int line, int column) {
    public enum Type {
        EOF, IDENTIFIER, NUMBER, STRING, LET, IF, ELSE, WHILE, FOR, RETURN, TRUE, FALSE, NULL, PLUS, MINUS, STAR, SLASH,
        PERCENT, BANG, BANG_EQUAL, EQUAL, EQUAL_EQUAL, LESS, LESS_EQUAL, GREATER, GREATER_EQUAL, AND_AND, OR_OR, LPAREN,
        RPAREN, LBRACE, RBRACE, LBRACKET, RBRACKET, COMMA, DOT, SEMICOLON, COLON, QUESTION
    }
}
