import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MarketService market = new MarketService();
        TradingService trade = new TradingService();

        User user = new User("Intern", 5000);

        while (true) {
            market.updateMarketPrices();
            market.displayMarket();

            System.out.println("Balance: $" + user.getBalance());
            System.out.println("1. Buy Stock\n2. Sell Stock\n3. View Portfolio\n4. Exit");
            int choice = sc.nextInt();

            if (choice == 4) break;

            switch (choice) {
                case 1:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();
                    Stock buyStock = market.getStock(buySymbol);

                    if (buyStock == null) {
                        System.out.println("Invalid symbol.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    trade.buyStock(user, buyStock, buyQty);
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();
                    Stock sellStock = market.getStock(sellSymbol);

                    if (sellStock == null) {
                        System.out.println("Invalid symbol.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    trade.sellStock(user, sellStock, sellQty);
                    break;

                case 3:
                    user.getPortfolio().displayPortfolio();
                    break;
            }
        }

        sc.close();
    }
}

