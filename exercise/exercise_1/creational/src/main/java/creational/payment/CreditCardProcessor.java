package creational.payment;

public class CreditCardProcessor implements PaymentProcessor {
    private final String merchantId;
    public CreditCardProcessor(String merchantId) { this.merchantId = merchantId; }
    @Override
    public void process(double amount) {
        System.out.println("Processing credit-card payment of " + amount + " using merchant " + merchantId);
    }
}
