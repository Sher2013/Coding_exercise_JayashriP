package creational.payment;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class UsageExamplePaymentFactory {
    private static final Logger LOG = Logger.getLogger(UsageExamplePaymentFactory.class.getName());

    public static void main(String[] args) {
        PaymentFactory factory = new PaymentFactory();

        factory.register("credit", ctx -> "card".equals(ctx.getString("method")), ctx -> {
            if ("transient".equals(ctx.getString("mode"))) {
                throw new TransientCreationException("Simulated gateway timeout for credit card");
            }
            return new CreditCardProcessor("MID-12345");
        });

        factory.register("paypal", ctx -> "paypal".equals(ctx.getString("method")), ctx -> new PayPalProcessor("payments@example.com"));

        Map<String,Object> attrs = new HashMap<>();
        attrs.put("method", "card");
        attrs.put("mode", "transient"); // will cause transient on credit
        PaymentContext ctx = new PaymentContext(attrs);

        factory.createWithImmediateRetry(ctx, 2)
               .ifPresentOrElse(p -> p.process(49.99), () -> LOG.severe("Could not create payment processor" ));
    }
}
