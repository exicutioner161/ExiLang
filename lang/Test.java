package lang;

import exilib.Utils;
import lexer.Lexer;

public class Test {
    public static void main(String[] args) {
        var tokens = Lexer.readFile("test.exlang");
        System.out.println(Utils.nanosToMillis(Utils.time(() -> Lexer.readFile("test.exlang"))) + " ms");
        for (var line : tokens) {
            for (var token : line) {
                System.out.print(token + " ");
            }
            System.out.println();
        }
    }
}
