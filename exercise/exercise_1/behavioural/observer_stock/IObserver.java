package observer_stock;

public interface IObserver {
    void update(String stockSymbol, double price);
}