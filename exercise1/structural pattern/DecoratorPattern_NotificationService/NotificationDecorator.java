package DecoratorPattern_NotificationService;

public abstract class NotificationDecorator implements Notification {
    protected Notification wrappedNotification;

    public NotificationDecorator(Notification notification) {
        this.wrappedNotification = notification;
    }

    @Override
    public void send(String message) throws NotificationException {
        wrappedNotification.send(message);
    }
}
