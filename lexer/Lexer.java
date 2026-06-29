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
    @SuppressWarnings("CallToPrintStackTrace")
    public static List<Token[]> readFile(String fileName) {
        try {
            return Files.readAllLines(Paths.get(fileName)).stream().map(Lexer::tokenize).filter(Objects::nonNull)
                    .toList();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Token[] tokenize(String line) {
        if (!line.contains(";")) {
            throw new IllegalArgumentException("Missing semicolon!");
        }
        if (line.indexOf(";") == line.lastIndexOf(";")) {
            var ln = line.substring(0, line.length() - 1);
            return tokenizeExpression(ln);
        }
        var parts = line.trim().split(";");
        var tokenLists = new Token[parts.length][];
        int totalTokens = 0;
        for (int i = 0; i < parts.length; i++) {
            tokenLists[i] = tokenizeExpression(parts[i]);
            if (tokenLists[i] != null) {
                totalTokens += tokenLists[i].length;
            }
        }
        var tokens = new Token[totalTokens];
        int index = 0;
        for (var tokenList : tokenLists) {
            if (tokenList != null) {
                System.arraycopy(tokenList, 0, tokens, index, tokenList.length);
                index += tokenList.length;
            }
        }
        return tokens;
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
        var tokens = new Token[len + 1];
        for (int i = 0; i < len; i++) {
            if (Utils.isInt(parts[i])) {
                tokens[i] = new Token(Integer.valueOf(parts[i]));
            } else if (Utils.isDouble(parts[i])) {
                tokens[i] = new Token(Double.valueOf(parts[i]));
            } else {
                tokens[i] = new Token(parts[i]);
            }
        }
        tokens[len] = new Token(";");
        return tokens;
    }
}