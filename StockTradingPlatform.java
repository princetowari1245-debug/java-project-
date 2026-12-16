import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StockTradingPlatform {
    static class Stock {
        final String symbol, company;
        double price;
        Stock(String symbol, String company, double price) {
            this.symbol = symbol; this.company = company; this.price = price;
        }
    }
    static class User {
        double cash = 100000.0;
        final Map<String, Integer> holdings = new LinkedHashMap<>();
    }
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, Stock> market = new LinkedHashMap<>();
    private static final User user = new User();
    private static final Path FILE = Paths.get("portfolio.txt");

    private static void setupMarket() {
        market.put("TCS", new Stock("TCS", "Tata Consultancy Services", 3850));
        market.put("INFY", new Stock("INFY", "Infosys", 1650));
        market.put("RELIANCE", new Stock("RELIANCE", "Reliance Industries", 2950));
        market.put("HDFCBANK", new Stock("HDFCBANK", "HDFC Bank", 1720));
        loadPortfolio();
    }
    private static double readPositive(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double n = Double.parseDouble(sc.nextLine().trim());
                if (n > 0 && Double.isFinite(n)) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a valid positive number.");
        }
    }
    private static int readQuantity() {
        while (true) {
            System.out.print("Quantity: ");
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n > 0) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Quantity must be a positive whole number.");
        }
    }
    private static void displayMarket() {
        System.out.println("\\nSYMBOL      COMPANY                              PRICE");
        for (Stock s : market.values())
            System.out.printf("%-11s %-35s ₹%.2f%n", s.symbol, s.company, s.price);
        System.out.println("(Demo prices; not live market data.)");
    }
    private static Stock findStock() {
        System.out.print("Stock symbol: ");
        Stock s = market.get(sc.nextLine().trim().toUpperCase(Locale.ROOT));
        if (s == null) System.out.println("Unknown stock symbol.");
        return s;
    }
    private static void buy() {
        Stock s = findStock(); if (s == null) return;
        int qty = readQuantity();
        double total = s.price * qty;
        if (total > user.cash) { System.out.println("Insufficient cash balance."); return; }
        user.cash -= total;
        user.holdings.merge(s.symbol, qty, Integer::sum);
        savePortfolio();
        System.out.printf("Bought %d %s for ₹%.2f%n", qty, s.symbol, total);
    }
    private static void sell() {
        Stock s = findStock(); if (s == null) return;
        int qty = readQuantity();
        int owned = user.holdings.getOrDefault(s.symbol, 0);
        if (qty > owned) { System.out.println("You do not own enough shares."); return; }
        user.cash += s.price * qty;
        int remaining = owned - qty;
        if (remaining == 0) user.holdings.remove(s.symbol);
        else user.holdings.put(s.symbol, remaining);
        savePortfolio();
        System.out.printf("Sold %d %s for ₹%.2f%n", qty, s.symbol, s.price * qty);
    }
    private static void portfolio() {
        double value = 0;
        System.out.println("\\nPORTFOLIO");
        System.out.printf("Cash balance: ₹%.2f%n", user.cash);
        for (Map.Entry<String,Integer> e : user.holdings.entrySet()) {
            Stock s = market.get(e.getKey());
            double worth = s.price * e.getValue(); value += worth;
            System.out.printf("%-10s Shares: %-5d Market value: ₹%.2f%n", s.symbol, e.getValue(), worth);
        }
        System.out.printf("Shares value: ₹%.2f%nTotal portfolio value: ₹%.2f%n", value, value + user.cash);
    }
    private static void savePortfolio() {
        try (BufferedWriter w = Files.newBufferedWriter(FILE)) {
            w.write(Double.toString(user.cash)); w.newLine();
            for (Map.Entry<String,Integer> e : user.holdings.entrySet()) {
                w.write(e.getKey() + "," + e.getValue()); w.newLine();
            }
        } catch (IOException e) { System.out.println("Could not save portfolio: " + e.getMessage()); }
    }
    private static void loadPortfolio() {
        if (!Files.exists(FILE)) return;
        try {
            List<String> lines = Files.readAllLines(FILE);
            if (!lines.isEmpty()) user.cash = Double.parseDouble(lines.get(0));
            for (int i = 1; i < lines.size(); i++) {
                String[] p = lines.get(i).split(",");
                if (p.length == 2 && market.containsKey(p[0]))
                    user.holdings.put(p[0], Integer.parseInt(p[1]));
            }
        } catch (Exception e) {
            System.out.println("Saved portfolio could not be loaded; starting a new demo portfolio.");
            user.cash = 100000; user.holdings.clear();
        }
    }
    public static void main(String[] args) {
        setupMarket();
        while (true) {
            System.out.println("\\n=== STOCK TRADING PLATFORM ===");
            System.out.println("1. View market  2. Buy  3. Sell  4. Portfolio  5. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> displayMarket();
                case "2" -> buy();
                case "3" -> sell();
                case "4" -> portfolio();
                case "5" -> { savePortfolio(); System.out.println("Portfolio saved. Goodbye!"); return; }
                default -> System.out.println("Choose an option from 1 to 5.");
            }
        }
    }
}
