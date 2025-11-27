



public class TradingService {

    public void buyStock(User user, Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;

        if (user.withdraw(cost)) {
            user.getPortfolio().buyStock(stock.getSymbol(), quantity);
            System.out.println("Bought " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Insufficient balance to buy.");
        }
    }

    public void sellStock(User user, Stock stock, int quantity) {
        boolean success = user.getPortfolio().sellStock(stock.getSymbol(), quantity);

        if (success) {
            double revenue = stock.getPrice() * quantity;
            user.deposit(revenue);
            System.out.println("Sold " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Not enough shares to sell.");
        }
    }
}

