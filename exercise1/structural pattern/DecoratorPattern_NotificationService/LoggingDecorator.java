package DecoratorPattern_NotificationService;

import java.util.logging.Logger;

public class LoggingDecorator extends NotificationDecorator {
    private static final Logger logger = Logger.getLogger(LoggingDecorator.class.getName());

    public LoggingDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) throws NotificationException {
        logger.info("[LOG] Sending: " + message);
        super.send(message);
    }
}
