import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A customer order. It is built from (composed of) OrderItem objects.
 */
public class Order {
    private final int id;
    private OrderStatus status;
    private final List<OrderItem> items;

    // New orders start as PENDING.
    public Order(int id, List<OrderItem> items) {
        this(id, OrderStatus.PENDING, items);
    }

    // Used when loading an order back from a file.
    public Order(int id, OrderStatus status, List<OrderItem> items) {
        this.id = id;
        this.status = status;
        this.items = new ArrayList<>(items);
    }

    public int getId() {
        return id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getLineTotal();
        }
        return total;
    }
}