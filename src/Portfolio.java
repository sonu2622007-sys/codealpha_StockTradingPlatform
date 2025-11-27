

import java.util.HashMap;

public class Portfolio {
    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int quantity) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
    }

    public boolean sellStock(String symbol, int quantity) {
        if (!holdings.containsKey(symbol) || holdings.get(symbol) < quantity) {
            return false;
        }
        holdings.put(symbol, holdings.get(symbol) - quantity);
        return true;
    }

    public void displayPortfolio() {
        System.out.println("----- Portfolio Summary -----");
        for (String symbol : holdings.keySet()) {
            System.out.println(symbol + " -> " + holdings.get(symbol) + " shares");
        }
        System.out.println("-----------------------------");
    }
}

