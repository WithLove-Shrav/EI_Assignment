package DecoratorPattern_NotificationService;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Notification notification = null;
        while (true) {
            try {
                System.out.println("Select Notification Type:");
                System.out.println("1. Email");
                System.out.println("2. SMS");
                System.out.println("3. Push");
                System.out.println("0. Exit");
                String choice = scanner.nextLine();
                if (choice.equals("0")) {
                    logger.info("Exiting application.");
                    break;
                }
                System.out.print("Enter message: ");
                String message = scanner.nextLine();
                if (message == null || message.trim().isEmpty()) {
                    System.out.println("Message cannot be empty.");
                    continue;
                }
                switch (choice) {
                    case "1":
                        notification = new EmailNotification();
                        break;
                    case "2":
                        notification = new SMSNotification();
                        break;
                    case "3":
                        notification = new PushNotification();
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }
                // Decorate with logging and retry
                notification = new LoggingDecorator(notification);
                notification = new RetryDecorator(notification, 3);
                notification.send(message);
            } catch (NotificationException e) {
                logger.severe("NotificationException: " + e.getMessage());
                System.out.println("Notification failed: " + e.getMessage());
            } catch (Exception e) {
                logger.severe("Unexpected error: " + e.getMessage());
                System.out.println("An unexpected error occurred. Please try again.");
            }
        }
        scanner.close();
    }
}
