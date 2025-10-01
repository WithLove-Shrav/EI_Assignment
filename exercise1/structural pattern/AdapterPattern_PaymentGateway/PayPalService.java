package AdapterPattern_PaymentGateway;

public class PayPalService {
    public boolean makePayment(double amount) {
        // Simulate payment processing
        return amount > 0;
    }
}
