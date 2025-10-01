package AdapterPattern_PaymentGateway;

import java.util.logging.Logger;

public class RazorpayAdapter implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(RazorpayAdapter.class.getName());
    private final RazorpayService razorpayService;

    public RazorpayAdapter(RazorpayService razorpayService) {
        this.razorpayService = razorpayService;
    }

    @Override
    public boolean processPayment(double amount) throws PaymentException {
        logger.info("Processing payment via Razorpay: $" + amount);
        try {
            return razorpayService.pay(amount);
        } catch (Exception e) {
            logger.severe("Razorpay payment failed: " + e.getMessage());
            throw new PaymentException("Razorpay payment failed", e);
        }
    }
}
