package DecoratorPattern_NotificationService;

import java.util.logging.Logger;

public class PushNotification implements Notification {
    private static final Logger logger = Logger.getLogger(PushNotification.class.getName());

    @Override
    public void send(String message) throws NotificationException {
        logger.info("Sending Push Notification: " + message);
        if (message == null || message.trim().isEmpty()) {
            throw new NotificationException("Push notification message cannot be empty.");
        }
        // Simulate sending push notification
        System.out.println("Push notification sent successfully.");
    }
}
