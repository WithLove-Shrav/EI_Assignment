package BankLoggerSingleton.src;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BankApp {
    private static final Logger logger = Logger.getLogger(BankApp.class.getName());
    private static final Scanner scanner = new Scanner(System.in);
    private static BankAccount account;

    public static void main(String[] args) {
        logger.info("Bank Logger Singleton Application Started.");
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        double initialBalance = 0;
        while (true) {
            System.out.print("Enter initial balance: ");
            String input = scanner.nextLine().trim();
            try {
                initialBalance = Double.parseDouble(input);
                if (initialBalance < 0)
                    throw new IllegalArgumentException("Balance must be non-negative.");
                break;
            } catch (Exception ex) {
                logger.warning("Invalid initial balance: " + ex.getMessage());
                System.out.println("Error: " + ex.getMessage());
            }
        }
        account = new BankAccount(name, initialBalance);
        boolean running = true;
        while (running) {
            try {
                showMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        deposit();
                        break;
                    case "2":
                        withdraw();
                        break;
                    case "3":
                        showBalance();
                        break;
                    case "4":
                        showLogs();
                        break;
                    case "5":
                        logger.info("Exiting application.");
                        running = false;
                        break;
                    default:
                        logger.warning("Invalid menu choice: " + choice);
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception ex) {
                logger.log(Level.SEVERE, "Error in main loop", ex);
                System.out.println("An error occurred: " + ex.getMessage());
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nBank Menu:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Show balance");
        System.out.println("4. View logs");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void deposit() {
        System.out.print("Enter deposit amount: ");
        String input = scanner.nextLine().trim();
        try {
            double amount = Double.parseDouble(input);
            account.deposit(amount);
            System.out.println("Deposited $" + amount);
        } catch (Exception ex) {
            logger.warning("Deposit failed: " + ex.getMessage());
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        String input = scanner.nextLine().trim();
        try {
            double amount = Double.parseDouble(input);
            account.withdraw(amount);
            System.out.println("Withdrew $" + amount);
        } catch (Exception ex) {
            logger.warning("Withdrawal failed: " + ex.getMessage());
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void showBalance() {
        System.out.println("Current balance: $" + account.getBalance());
    }

    private static void showLogs() {
        System.out.println("Logs:");
        for (String log : LoggerSingleton.getInstance().getLogs()) {
            System.out.println("- " + log);
        }
    }
}
