package lexer;

import exilib.Utils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

public class Lexer {
    private Lexer() {}

    /**
     * Reads a file and tokenizes each line.
     *
     * @param fileName the path to the file to read
     * @return a list of token arrays, one per line
     */
    public static List<Token[]> readFile(String fileName) {
        try {
            return Files.readAllLines(Paths.get(fileName)).stream().map(Lexer::tokenizeExpression)
                    .filter(Objects::nonNull).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tokenizes a expression.
     *
     * @param expression the expression to tokenize
     * @return an array of tokens
     */
    public static Token[] tokenizeExpression(String expression) {
        if (expression.isEmpty()) {
            return null;
        }
        var parts = expression.trim().split(" ");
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