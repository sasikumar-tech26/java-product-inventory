
public class Product {

    private final int id;
    private final String name;
    private final double price;
    private int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity) {

        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public boolean increaseStock(int amount) {

        if (amount <= 0) {
            return false;
        }

        stockQuantity += amount;
        return true;
    }

    public boolean decreaseStock(int amount) {

        if (amount <= 0 || amount > stockQuantity) {
            return false;
        }

        stockQuantity -= amount;
        return true;
    }

    @Override
    public String toString() {

        return String.format(
            "ID: %-4d Name: %-20s Price: Rs. %8.2f Stock: %d",
            id, name, price, stockQuantity
        );
    }
}
