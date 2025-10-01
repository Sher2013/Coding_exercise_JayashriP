package observer_stock;

public class MainObserverDemo {
    public static void main(String[] args) {
        StockTicker ticker = new StockTicker();

        PriceDisplay display1 = new PriceDisplay("A");
        PriceDisplay display2 = new PriceDisplay("B");

        ticker.registerObserver(display1);
        ticker.registerObserver(display2);

        ticker.setStockPrice("AAPL", 176.5);
        ticker.setStockPrice("GOOG", 2843.2);

        ticker.removeObserver(display1);

        ticker.setStockPrice("TSLA", 895.3);
    }
}