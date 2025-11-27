


import java.util.HashMap;
import java.util.Random;

public class MarketService {
    private HashMap<String, Stock> market = new HashMap<>();
    private Random random = new Random();

    public MarketService() {
        market.put("AAPL", new Stock("AAPL", 180.0));
        market.put("TSLA", new Stock("TSLA", 250.0));
        market.put("GOOGL", new Stock("GOOGL", 150.0));
    }

    public Stock getStock(String symbol) {
        return market.get(symbol);
    }

    public void updateMarketPrices() {
        for (Stock stock : market.values()) {
            double newPrice = stock.getPrice() + (random.nextDouble() * 10 - 5);
            stock.updatePrice(Math.max(newPrice, 1));
        }
    }

    public void displayMarket() {
        System.out.println("------ Stock Market ------");
        for (Stock stock : market.values()) {
            System.out.println(stock.getSymbol() + ": $" + stock.getPrice());
        }
        System.out.println("--------------------------");
    }
}

