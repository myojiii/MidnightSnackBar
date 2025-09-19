package midnightsnackbar;

import java.util.HashMap;

public class OrderManager {

    private static HashMap<String, Integer> orders = new HashMap<>();
    private static HashMap<String, Double> prices = new HashMap<>(); // Added prices map

    public static HashMap<String, Integer> getOrders() {
        return orders;
    }

    public static void setOrders(HashMap<String, Integer> newOrders) {
        orders = newOrders;
    }

    public static void addToOrder(String itemName, int quantity) {
        orders.put(itemName, orders.getOrDefault(itemName, 0) + quantity);
    }

    // Get prices
    public static HashMap<String, Double> getPrices() {
        return prices;
    }

    // Set prices
    public static void setPrices(HashMap<String, Double> newPrices) {
        prices = newPrices;
    }
    
      public static double getSubAmount() {
        double subAmount = 0.0;
        for (String item : orders.keySet()) {
            int quantity = orders.get(item);
            double price = prices.getOrDefault(item, 0.0);
            subAmount += quantity * price;
        }
        return subAmount;
    }

    // Get totalamount
    public static double getTotalAmount() {
        return getSubAmount(); // In this example, total amount is the same as subamount
    }
}
