import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();
    private static final FileStorage storage = new FileStorage("products.txt", "orders.txt");
    private static OrderService orderService;

    public static void main(String[] args) {
        // Load saved data (missing/corrupted files just give empty lists).
        for (Product p : storage.loadProducts()) {
            inventory.addProduct(p);
        }
        orderService = new OrderService(inventory, storage.loadOrders());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    inventory.listProducts();
                    break;
                case 3:
                    changeStock(true);
                    break;
                case 4:
                    changeStock(false);
                    break;
                case 5:
                    placeOrder();
                    break;
                case 6:
                    orderService.printOrderHistory();
                    break;
                case 7:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-7.");
            }
        }

        // Save current state before exiting.
        storage.saveProducts(inventory.getProducts());
        storage.saveOrders(orderService.getOrders());
        System.out.println("Data saved. Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Product Catalog =====");
        System.out.println("1) Add product");
        System.out.println("2) List products");
        System.out.println("3) Increase stock");
        System.out.println("4) Decrease stock");
        System.out.println("5) Place order");
        System.out.println("6) View order history");
        System.out.println("7) Exit");
    }

    private static void addProduct() {
        int id = readInt("Product ID: ");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        double price = readDouble("Price: ");
        int stock = readInt("Initial stock: ");

        try {
            Product product = new Product(id, name, price, stock);
            if (inventory.addProduct(product)) {
                System.out.println("Added: " + name);
            } else {
                System.out.println("Error: a product with ID " + id + " already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void changeStock(boolean increase) {
        int id = readInt("Product ID: ");
        Product product = inventory.findById(id);
        if (product == null) {
            System.out.println("Error: no product with ID " + id + ".");
            return;
        }
        int amount = readInt("Amount: ");

        if (increase) {
            if (product.increaseStock(amount)) {
                System.out.println("Stock increased. " + product.getName()
                        + " now has " + product.getStockQuantity() + " in stock.");
            } else {
                System.out.println("Error: amount must be greater than 0.");
            }
        } else {
            if (product.decreaseStock(amount)) {
                System.out.println("Stock decreased. " + product.getName()
                        + " now has " + product.getStockQuantity() + " in stock.");
            } else if (amount <= 0) {
                System.out.println("Error: amount must be greater than 0.");
            } else {
                System.out.println("Error: only " + product.getStockQuantity()
                        + " in stock; cannot remove " + amount + ".");
            }
        }
    }

    private static void placeOrder() {
        List<OrderItem> items = new ArrayList<>();
        System.out.println("Add items to the order. Enter -1 as the product ID when finished.");

        while (true) {
            int productId = readInt("Product ID (-1 to finish): ");
            if (productId == -1) {
                break;
            }
            Product product = inventory.findById(productId);
            if (product == null) {
                System.out.println("Error: no product with ID " + productId + ".");
                continue;
            }
            int quantity = readInt("Quantity of " + product.getName() + ": ");
            if (quantity <= 0) {
                System.out.println("Error: quantity must be greater than 0.");
                continue;
            }
            // The price is copied into the item now (priceAtPurchase).
            items.add(new OrderItem(productId, quantity, product.getPrice()));
            System.out.println("Added " + quantity + " x " + product.getName());
        }

        Order order = orderService.placeOrder(items);
        if (order != null) {
            System.out.println(String.format("Order #%d placed. Total: $%.2f",
                    order.getId(), order.getTotal()));
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g. 19.99).");
            }
        }
    }
}