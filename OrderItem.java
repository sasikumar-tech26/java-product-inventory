/**
 * One line of an order: which product, how many, and the price at the time of purchase.
 * The price is stored here so later price changes don't rewrite order history.
 */
public class OrderItem {
    private final int productId;
    private final int quantity;
    private final double priceAtPurchase;

    public OrderItem(int productId, int quantity, double priceAtPurchase) {
        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }

    public double getLineTotal() {
        return quantity * priceAtPurchase;
    }
}