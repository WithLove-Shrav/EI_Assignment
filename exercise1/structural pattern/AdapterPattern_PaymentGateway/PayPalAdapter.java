package AdapterPattern_PaymentGateway;

import java.util.logging.Logger;

public class PayPalAdapter implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(PayPalAdapter.class.getName());
    private final PayPalService payPalService;

    public PayPalAdapter(PayPalService payPalService) {
        this.payPalService = payPalService;
    }

    @Override
    public boolean processPayment(double amount) throws PaymentException {
        logger.info("Processing payment via PayPal: $" + amount);
        try {
            return payPalService.makePayment(amount);
        } catch (Exception e) {
            logger.severe("PayPal payment failed: " + e.getMessage());
            throw new PaymentException("PayPal payment failed", e);
        }
    }
}
