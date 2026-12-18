public class Product {
    private final int id;
    private final String name;
    private final double price;
    private int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        // Commas are our file separator, so they can't appear inside a name.
        if (name.contains(",")) {
            throw new IllegalArgumentException("Name cannot contain commas.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.id = id;
        this.name = name.trim();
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
        return String.format("ID: %-4d Name: %-20s Price: $%8.2f Stock: %d",
                id, name, price, stockQuantity);
    }
}