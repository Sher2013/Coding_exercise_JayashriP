package creational.payment;

public interface PaymentCreator {
    PaymentProcessor create(PaymentContext ctx) throws TransientCreationException;
}
