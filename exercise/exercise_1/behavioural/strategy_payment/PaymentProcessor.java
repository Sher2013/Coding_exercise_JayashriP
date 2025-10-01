package strategy_payment;

public class PaymentProcessor {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void process(double amount) {
        if (strategy == null) {
            System.out.println("No payment strategy selected!");
            return;
        }
        boolean success = strategy.pay(amount);
        if (success) {
            System.out.println("Payment of $" + amount + " successful.\n");
        } else {
            System.out.println("Payment of $" + amount + " failed.\n");
        }
    }
}