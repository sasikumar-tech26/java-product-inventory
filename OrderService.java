import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final Inventory inventory;
    private final List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public OrderService(Inventory inventory, List<Order> existingOrders) {
        this.inventory = inventory;
        for (Order order : existingOrders) {
            orders.add(order);
            if (order.getId() >= nextOrderId) {
                nextOrderId = order.getId() + 1;
            }
        }
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    /**
     * Places an order. All items are checked FIRST; stock is only reduced if every
     * item is available. Returns the new Order, or null if it was rejected.
     */
    public Order placeOrder(List<OrderItem> items) {
        if (items.isEmpty()) {
            System.out.println("Order rejected: it has no items.");
            return null;
        }

        // Step 1: total up how much of each product is needed
        // (the same product may appear on more than one line).
        Map<Integer, Integer> needed = new LinkedHashMap<>();
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                System.out.println("Order rejected: quantity for product ID "
                        + item.getProductId() + " must be greater than 0.");
                return null;
            }
            needed.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        // Step 2: check everything. Nothing is changed in this loop.
        for (Map.Entry<Integer, Integer> entry : needed.entrySet()) {
            Product product = inventory.findById(entry.getKey());
            if (product == null) {
                System.out.println("Order rejected: product ID " + entry.getKey()
                        + " does not exist.");
                return null;
            }
            if (product.getStockQuantity() < entry.getValue()) {
                System.out.println("Order rejected: not enough stock for '"
                        + product.getName() + "' (ID " + product.getId() + "). Requested "
                        + entry.getValue() + ", available " + product.getStockQuantity() + ".");
                return null;
            }
        }

        // Step 3: every check passed, so it is now safe to reduce stock.
        Order order = new Order(nextOrderId++, items); // starts as PENDING
        for (Map.Entry<Integer, Integer> entry : needed.entrySet()) {
            inventory.findById(entry.getKey()).decreaseStock(entry.getValue());
        }
        order.setStatus(OrderStatus.COMPLETED);
        orders.add(order);
        return order;
    }

    public void printOrderHistory() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        System.out.println("---- Order History ----");
        for (Order order : orders) {
            System.out.println("Order #" + order.getId() + " [" + order.getStatus() + "]");
            for (OrderItem item : order.getItems()) {
                Product product = inventory.findById(item.getProductId());
                String name = (product != null) ? product.getName() : "(unknown product)";
                System.out.println(String.format("   %-20s (ID %d)  x%d  @ $%.2f = $%.2f",
                        name, item.getProductId(), item.getQuantity(),
                        item.getPriceAtPurchase(), item.getLineTotal()));
            }
            System.out.println(String.format("   Total: $%.2f", order.getTotal()));
        }
    }
}