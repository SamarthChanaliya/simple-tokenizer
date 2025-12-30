import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Tokenizer (type 'exit' to quit)");

        while (true) {
            System.out.print("$ ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String tokens = parseTokens(input);
            System.out.println(tokens);
        }

        scanner.close();
    }

    private static String parseTokens(String input) {
        final char WHITESPACE = ' ';
        StringBuilder stringBuilder = new StringBuilder();
        ArrayList<String> tokens = new ArrayList<>();

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != WHITESPACE){
                stringBuilder.append(input.charAt(i));
            } else if (input.charAt(i) == WHITESPACE && !stringBuilder.isEmpty()) {
                tokens.add(stringBuilder.toString());
                stringBuilder.setLength(0);
            }
        }
        if (!stringBuilder.isEmpty()){
            tokens.add(stringBuilder.toString());
        }
        return tokens.toString();
    }
}