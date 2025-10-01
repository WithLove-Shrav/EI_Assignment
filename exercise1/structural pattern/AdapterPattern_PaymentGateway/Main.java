package AdapterPattern_PaymentGateway;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentGateway gateway = null;
        while (true) {
            try {
                System.out.println("Select Payment Gateway:");
                System.out.println("1. PayPal");
                System.out.println("2. Stripe");
                System.out.println("3. Razorpay");
                System.out.println("0. Exit");
                String choice = scanner.nextLine();
                if (choice.equals("0")) {
                    logger.info("Exiting application.");
                    break;
                }
                System.out.print("Enter amount: ");
                String amountStr = scanner.nextLine();
                double amount = Double.parseDouble(amountStr);
                if (amount <= 0) {
                    System.out.println("Amount must be positive.");
                    continue;
                }
                switch (choice) {
                    case "1":
                        gateway = new PayPalAdapter(new PayPalService());
                        break;
                    case "2":
                        gateway = new StripeAdapter(new StripeService());
                        break;
                    case "3":
                        gateway = new RazorpayAdapter(new RazorpayService());
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }
                boolean success = gateway.processPayment(amount);
                if (success) {
                    System.out.println("Payment of $" + amount + " processed via "
                            + gateway.getClass().getSimpleName().replace("Adapter", "") + ".");
                } else {
                    System.out.println("Payment failed.");
                }
            } catch (PaymentException e) {
                logger.severe("PaymentException: " + e.getMessage());
                System.out.println("Payment failed: " + e.getMessage());
            } catch (NumberFormatException e) {
                logger.warning("Invalid amount entered.");
                System.out.println("Invalid amount. Please enter a valid number.");
            } catch (Exception e) {
                logger.severe("Unexpected error: " + e.getMessage());
                System.out.println("An unexpected error occurred. Please try again.");
            }
        }
        scanner.close();
    }
}
