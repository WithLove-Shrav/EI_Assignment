package DecoratorPattern_NotificationService;

import java.util.logging.Logger;

public class EmailNotification implements Notification {
    private static final Logger logger = Logger.getLogger(EmailNotification.class.getName());

    @Override
    public void send(String message) throws NotificationException {
        logger.info("Sending Email: " + message);
        if (message == null || message.trim().isEmpty()) {
            throw new NotificationException("Email message cannot be empty.");
        }
        // Simulate sending email
        System.out.println("Email sent successfully.");
    }
}
