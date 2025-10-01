package creational.payment;

public class PayPalProcessor implements PaymentProcessor {
    private final String accountEmail;
    public PayPalProcessor(String accountEmail) { this.accountEmail = accountEmail; }
    @Override
    public void process(double amount) {
        System.out.println("Processing PayPal payment of " + amount + " for " + accountEmail);
    }
}
