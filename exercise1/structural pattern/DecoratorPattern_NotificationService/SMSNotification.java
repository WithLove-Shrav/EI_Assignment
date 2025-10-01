package DecoratorPattern_NotificationService;

import java.util.logging.Logger;

public class SMSNotification implements Notification {
    private static final Logger logger = Logger.getLogger(SMSNotification.class.getName());

    @Override
    public void send(String message) throws NotificationException {
        logger.info("Sending SMS: " + message);
        if (message == null || message.trim().isEmpty()) {
            throw new NotificationException("SMS message cannot be empty.");
        }
        // Simulate sending SMS
        System.out.println("SMS sent successfully.");
    }
}
