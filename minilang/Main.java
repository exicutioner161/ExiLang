package minilang;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java minilang.Main <source-file.minilang>");
            System.exit(1);
        }
        String sourceFile = args[0];
    }
}
