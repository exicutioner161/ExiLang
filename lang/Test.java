package lang;

import lexer.Lexer;

public class Test {
    public static void main(String[] args) {
        var tokens = Lexer.readFile("test.exlang");
        for (var line : tokens) {
            for (var token : line) {
                System.out.print(token + " ");
            }
            System.out.println();
        }
    }
}
