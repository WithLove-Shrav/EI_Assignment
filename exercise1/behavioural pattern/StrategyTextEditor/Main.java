package StrategyTextEditor;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                try {
                    System.out.print("Enter text: ");
                    String input = scanner.nextLine();
                    if (input == null || input.trim().isEmpty()) {
                        System.out.println("Text cannot be empty.");
                        continue;
                    }
                    System.out.println("Choose format: 1. Uppercase 2. Lowercase 3. Capitalize");
                    String choice = scanner.nextLine();
                    switch (choice) {
                        case "1":
                            editor.setStrategy(new UpperCaseStrategy());
                            break;
                        case "2":
                            editor.setStrategy(new LowerCaseStrategy());
                            break;
                        case "3":
                            editor.setStrategy(new CapitalizeStrategy());
                            break;
                        default:
                            System.out.println("Invalid choice. Try again.");
                            continue;
                    }
                    String result = editor.formatText(input);
                    System.out.println("Formatted Text: " + result);
                } catch (Exception e) {
                    logger.severe("Error: " + e.getMessage());
                    System.out.println("An error occurred. Please try again.");
                }
            }
        }
    }
}
