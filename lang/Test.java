package lang;

import exilib.Utils;
import lexer.Lexer;

public class Test {
    public static void main(String[] args) {
        Utils.print(Lexer.tokenizeExpression("let x = 5 * 2;"));
        System.out.println(Utils.nanosToMillis(Utils.time(() -> Lexer.tokenizeExpression("let x = 5 * 2;"))) + " ms");
        var tokens = Lexer.readFile("test.exlang");
        for (var line : tokens) {
            for (var token : line) {
                System.out.print(token + " ");
            }
            System.out.println();
        }
        System.out.println(Utils.nanosToMillis(Utils.time(() -> Lexer.readFile("test.exlang"))) + " ms");
    }
}
