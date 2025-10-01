package AdapterPattern_PaymentGateway;

import java.util.logging.Logger;

public class StripeAdapter implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(StripeAdapter.class.getName());
    private final StripeService stripeService;

    public StripeAdapter(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @Override
    public boolean processPayment(double amount) throws PaymentException {
        logger.info("Processing payment via Stripe: $" + amount);
        try {
            return stripeService.charge(amount);
        } catch (Exception e) {
            logger.severe("Stripe payment failed: " + e.getMessage());
            throw new PaymentException("Stripe payment failed", e);
        }
    }
}
