package lexer;

import exilib.Utils;

public class Lexer {
    private Lexer() {}

    public static Token[] tokenizeLine(String line) {
        if (line.isEmpty()) {
            return null;
        }
        var parts = line.trim().split(" ");
        var len = parts.length;
        parts[len - 1] = parts[len - 1].substring(0, parts[len - 1].length() - 1);
        var tokens = new Token[len + 1];
        int i;
        int lastTokenIndex = len;
        for (i = 0; i < lastTokenIndex; i++) {
            if (Utils.isInt(parts[i])) {
                tokens[i] = new Token(Integer.valueOf(parts[i]));
            } else if (Utils.isDouble(parts[i])) {
                tokens[i] = new Token(Double.valueOf(parts[i]));
            } else {
                tokens[i] = new Token(parts[i]);
            }
        }
        tokens[lastTokenIndex] = new Token(";");
        return tokens;
    }
}