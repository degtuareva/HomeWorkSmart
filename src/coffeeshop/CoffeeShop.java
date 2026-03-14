package coffeeshop;

import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    public List<MenuItem> menu = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public void addToMenu(MenuItem item) {
        menu.add(item);
        CoffeeShopStats.incrementTotalItems();
    }

    public void placeOrder(List<MenuItem> items) {
        Order order = new Order(items);
        orders.add(order);
        CoffeeShopStats.incrementTotalOrders();
        order.process();
    }

    public void printMenu() {
        System.out.println("=== MENU ===");
        for (MenuItem item : menu) {
            System.out.println(item.getName() + " - $" + item.getPrice());
        }
    }

    public double getTotalRevenue() {
        double total = 0;
        for (Order order : orders) {
            total += order.getTotalPrice();
        }
        return total;
    }

    public class Order {
        private List<MenuItem> items;
        private double totalPrice;

        public Order(List<MenuItem> items) {
            this.items = items;
            calculateTotal();
        }

        private void calculateTotal() {
            totalPrice = 0;
            for (MenuItem item : items) {
                totalPrice += item.getPrice();
            }
        }

        public void process() {
            System.out.println("Processing order with " + items.size() + " items:");
            for (MenuItem item : items) {
                if (item instanceof Preparable) {
                    ((Preparable) item).prepare();
                }
            }
            System.out.println("Total: $" + totalPrice);
            CoffeeShopStats.addRevenue(totalPrice);
        }

        public double getTotalPrice() {
            return totalPrice;
        }
    }

    public static class CoffeeShopStats {
        private static int totalOrders = 0;
        private static int totalItems = 0;
        private static double totalRevenue = 0.0;

        public static void incrementTotalOrders() {
            totalOrders++;
        }

        public static void incrementTotalItems() {
            totalItems++;
        }

        public static void addRevenue(double amount) {
            totalRevenue += amount;
        }

        public static int getTotalOrders() {
            return totalOrders;
        }

        public static int getTotalItems() {
            return totalItems;
        }

        public static double getTotalRevenue() {
            return totalRevenue;
        }
    }
}
