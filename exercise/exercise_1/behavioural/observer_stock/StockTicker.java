package observer_stock;

import java.util.ArrayList;
import java.util.List;

public class StockTicker implements ISubject {
    private List<IObserver> observers = new ArrayList<>();

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String stockSymbol, double price) {
        for (IObserver observer : observers) {
            observer.update(stockSymbol, price);
        }
    }

    public void setStockPrice(String stockSymbol, double price) {
        System.out.println("\n[StockTicker] " + stockSymbol + " price updated to " + price);
        notifyObservers(stockSymbol, price);
    }
}