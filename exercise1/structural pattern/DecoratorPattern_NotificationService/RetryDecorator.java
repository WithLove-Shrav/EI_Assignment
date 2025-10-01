package DecoratorPattern_NotificationService;

public class RetryDecorator extends NotificationDecorator {
    private final int maxRetries;

    public RetryDecorator(Notification notification, int maxRetries) {
        super(notification);
        this.maxRetries = maxRetries;
    }

    @Override
    public void send(String message) throws NotificationException {
        int attempt = 0;
        while (attempt < maxRetries) {
            try {
                System.out.println("[RETRY] Attempt " + (attempt + 1) + "...");
                super.send(message);
                return;
            } catch (NotificationException e) {
                attempt++;
                if (attempt >= maxRetries) {
                    throw new NotificationException("All retry attempts failed.", e);
                }
            }
        }
    }
}
