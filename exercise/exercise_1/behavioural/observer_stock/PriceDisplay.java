package observer_stock;

public class PriceDisplay implements IObserver {
    private String displayId;

    public PriceDisplay(String id) {
        this.displayId = id;
    }

    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("[Display " + displayId + "] " + stockSymbol + " => " + price);
    }
}