package DecoratorPattern_NotificationService;

public interface Notification {
    void send(String message) throws NotificationException;
}
