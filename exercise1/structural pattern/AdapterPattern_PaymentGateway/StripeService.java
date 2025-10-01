package AdapterPattern_PaymentGateway;

public class StripeService {
    public boolean charge(double amount) {
        // Simulate payment processing
        return amount > 0;
    }
}
