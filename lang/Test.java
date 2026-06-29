package lang;

import exilib.Utils;
import lexer.Lexer;
import lexer.Token;

public class Test {
    public static void main(String[] args) {
        System.out.println(new Token(1));
        System.out.println(new Token(2.5));
        System.out.println(new Token("hello"));
        System.out.println(new Token(";"));
        System.out.println();
        System.out.println(new Token("LET") + " " + new Token("x") + " " + new Token("=") + " " + new Token("5") + " "
                + new Token("+") + " " + new Token(3) + " " + new Token(";"));
        Utils.print(Lexer.tokenizeLine("let x = 5 * 2;"));
        System.out.println(Utils.nanosToMillis(Utils.time(() -> Lexer.tokenizeLine("let x = 5 * 2;"))) + " ms");
    }
}
