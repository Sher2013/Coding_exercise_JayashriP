package strategy_payment;

public class MainStrategyDemo {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        processor.setPaymentStrategy(new CreditCardPayment("1234-5678-9876"));
        processor.process(250.75);

        processor.setPaymentStrategy(new PayPalPayment("user@example.com"));
        processor.process(120.50);
    }
}