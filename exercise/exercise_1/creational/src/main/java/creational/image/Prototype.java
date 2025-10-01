package creational.image;

public interface Prototype<T extends Prototype<T>> {
    T copy();
    void reset();
}
