import java.util.*;
class Stock {
    String symbol;
    double price;
    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
    @Override
    public String toString() {
        return symbol + " @ Rs." + price;
    }
}
class Portfolio {
    String owner;
    HashMap<String, Integer> holdings = new HashMap<>();
    double balance;
    public Portfolio(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
    public void buyStock(Stock stock, int quantity) {
        double totalCost = stock.price * quantity;
        if (totalCost > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance -= totalCost;
        holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
        System.out.println("Bought " + quantity + " shares of " + stock.symbol);
    }
    public void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (quantity > owned) {
            System.out.println("You don’t own enough shares to sell.");
            return;
        }
        balance += stock.price * quantity;
        holdings.put(stock.symbol, owned - quantity);
        System.out.println("Sold " + quantity + " shares of " + stock.symbol);
    }
    public void showPortfolio(Map<String, Stock> market) {
        System.out.println("\n" + owner + "'s Portfolio:");
        System.out.println("Balance: Rs." + balance);
        if (holdings.isEmpty()) {
            System.out.println("No holdings.");
        } else {
            for (String symbol : holdings.keySet()) {
                int qty = holdings.get(symbol);
                double currentValue = qty * market.get(symbol).price;
                System.out.println(symbol + ": " + qty + " shares | Value: Rs." + currentValue);
            }
        }
    }
}
public class StockTradingPlatform {
    private static Map<String, Stock> market = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        market.put("TCS", new Stock("TCS", 3550.0));
        market.put("INFY", new Stock("INFY", 1440.0));
        market.put("RELIANCE", new Stock("RELIANCE", 2650.0));
        market.put("HDFCBANK", new Stock("HDFCBANK", 1600.0));
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Portfolio portfolio = new Portfolio(name, 10000.0);
        int choice;
        do {
            System.out.println("\n>>> Stock Trading Platform <<<");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> displayMarket();
                case 2 -> handleBuy(portfolio);
                case 3 -> handleSell(portfolio);
                case 4 -> portfolio.showPortfolio(market);
                case 5 -> System.out.println("Exiting trading platform...");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 5);
    }
    private static void displayMarket() {
        System.out.println("\nCurrent Market Prices:");
        for (Stock stock : market.values()) {
            System.out.println(stock);
        }
    }
    private static void handleBuy(Portfolio p) {
        System.out.print("Enter stock symbol to buy: ");
        String symbol = sc.nextLine().toUpperCase();
        if (!market.containsKey(symbol)) {
            System.out.println("Stock not found.");
            return;
        }
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();
        p.buyStock(market.get(symbol), qty);
    }
    private static void handleSell(Portfolio p) {
        System.out.print("Enter stock symbol to sell: ");
        String symbol = sc.nextLine().toUpperCase();
        if (!market.containsKey(symbol)) {
            System.out.println("Stock not found.");
            return;
        }
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();
        p.sellStock(market.get(symbol), qty);
    }
}