package stockwatch;

public class Stock {
    private String symbol;
    private String name;
    private double lastPrice;

    public Stock(String symbol, String name, double lastPrice) {
        this.symbol = symbol;
        this.name = name;
        this.lastPrice = lastPrice;
    }

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public double getLastPrice() { return lastPrice; }

    @Override
    public String toString() {
        return symbol + " - " + name + " ($" + lastPrice + ")";
    }
}