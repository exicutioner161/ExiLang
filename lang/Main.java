package lang;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java -jar exlang.jar <source-file.exilang>");
            System.exit(1);
        }
        String sourceFile = args[0];
    }
}
