package lexer;

public class Token {
    private static final byte NULL_TOKEN = 0;
    private static final byte DECLARATION_TOKEN = 1;
    private static final byte IDENTIFIER_TOKEN = 2;
    private static final byte INTEGER_TOKEN = 3;
    private static final byte DECIMAL_TOKEN = 4;
    private static final byte STRING_TOKEN = 5;
    private static final byte SEMICOLON_TOKEN = 6;
    private static final byte FUNCTION_TOKEN = 7;
    private static final byte EQUALS_TOKEN = 8;
    private static final byte PLUS_TOKEN = 9;
    private static final byte MINUS_TOKEN = 10;
    private static final byte MULTIPLY_TOKEN = 11;
    private static final byte DIVIDE_TOKEN = 12;
    private byte tokenNum;
    private Integer wholeNum;
    private Double decimalNum;
    private String str;

    public Token(String str) {
        if (str == null || str.equals("null")) {
            this.str = null;
            this.tokenNum = NULL_TOKEN;
            return;
        }
        this.str = str;
        if (str.charAt(0) == '"') {
            this.tokenNum = STRING_TOKEN;
            return;
        }
        if (str.length() > 3 && str.charAt(str.length() - 3) == '(' && str.charAt(str.length() - 2) == ')') {
            this.tokenNum = FUNCTION_TOKEN;
            return;
        }
        this.tokenNum = switch (str) {
        case "let" -> DECLARATION_TOKEN;
        case ";" -> SEMICOLON_TOKEN;
        case "=" -> EQUALS_TOKEN;
        case "+" -> PLUS_TOKEN;
        case "-" -> MINUS_TOKEN;
        case "*" -> MULTIPLY_TOKEN;
        case "/" -> DIVIDE_TOKEN;
        default -> IDENTIFIER_TOKEN;
        };
    }

    public Token(int wholeNum) {
        this.wholeNum = wholeNum;
        this.tokenNum = INTEGER_TOKEN;
    }

    public Token(double decimalNum) {
        this.decimalNum = decimalNum;
        this.tokenNum = DECIMAL_TOKEN;
    }

    private static String formatToken(String tokenType, Object value) {
        var sb = new StringBuilder();
        sb.append(tokenType).append("(").append(value).append(")");
        return sb.toString();
    }

    public byte getToken() { return tokenNum; }

    @Override
    public String toString() {
        return switch (tokenNum) {
        case NULL_TOKEN -> "NULL";
        case DECLARATION_TOKEN -> "LET";
        case IDENTIFIER_TOKEN -> formatToken("IDENTIFER", str);
        case INTEGER_TOKEN -> formatToken("INTEGER", wholeNum);
        case DECIMAL_TOKEN -> formatToken("DECIMAL", decimalNum);
        case STRING_TOKEN -> formatToken("STRING", str);
        case SEMICOLON_TOKEN -> "SEMICOLON";
        case EQUALS_TOKEN -> "EQUALS";
        case PLUS_TOKEN -> "PLUS";
        case MINUS_TOKEN -> "MINUS";
        case MULTIPLY_TOKEN -> "MULTIPLY";
        case DIVIDE_TOKEN -> "DIVIDE";
        default -> "NULL";
        };
    }
}
