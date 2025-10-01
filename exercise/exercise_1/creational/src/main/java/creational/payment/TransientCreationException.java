package creational.payment;

public class TransientCreationException extends Exception {
    public TransientCreationException(String message) { super(message); }
    public TransientCreationException(String message, Throwable cause) { super(message, cause); }
}
