package AdapterPattern_PaymentGateway;

public interface PaymentGateway {
    boolean processPayment(double amount) throws PaymentException;
}
