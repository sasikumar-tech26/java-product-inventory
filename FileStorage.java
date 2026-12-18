import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads products and orders as plain text lines.
 *
 * products.txt : id,name,price,stock
 * orders.txt   : orderId,STATUS,productId:quantity:price;productId:quantity:price
 */
public class FileStorage {
    private final String productsFile;
    private final String ordersFile;

    public FileStorage(String productsFile, String ordersFile) {
        this.productsFile = productsFile;
        this.ordersFile = ordersFile;
    }

    // ---------- Products ----------

    public void saveProducts(List<Product> products) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(productsFile))) {
            for (Product p : products) {
                writer.write(p.getId() + "," + p.getName() + ","
                        + p.getPrice() + "," + p.getStockQuantity());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: could not save products: " + e.getMessage());
        }
    }

    /** Returns the saved products, or an empty list if the file is missing or corrupted. */
    public List<Product> loadProducts() {
        List<Product> products = new ArrayList<>();
        File file = new File(productsFile);
        if (!file.exists()) {
            return products; // first run: nothing saved yet
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 4) {
                    throw new IllegalArgumentException("bad product line: " + line);
                }
                products.add(new Product(
                        Integer.parseInt(parts[0].trim()),
                        parts[1],
                        Double.parseDouble(parts[2].trim()),
                        Integer.parseInt(parts[3].trim())));
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Warning: " + productsFile
                    + " is unreadable or corrupted (" + e.getMessage()
                    + "). Starting with an empty catalog.");
            return new ArrayList<>();
        }
        return products;
    }

    // ---------- Orders ----------

    public void saveOrders(List<Order> orders) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ordersFile))) {
            for (Order order : orders) {
                StringBuilder line = new StringBuilder();
                line.append(order.getId()).append(",")
                    .append(order.getStatus().name()).append(",");
                List<OrderItem> items = order.getItems();
                for (int i = 0; i < items.size(); i++) {
                    OrderItem item = items.get(i);
                    if (i > 0) {
                        line.append(";");
                    }
                    line.append(item.getProductId()).append(":")
                        .append(item.getQuantity()).append(":")
                        .append(item.getPriceAtPurchase());
                }
                writer.write(line.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: could not save orders: " + e.getMessage());
        }
    }

    /** Returns the saved orders, or an empty list if the file is missing or corrupted. */
    public List<Order> loadOrders() {
        List<Order> orders = new ArrayList<>();
        File file = new File(ordersFile);
        if (!file.exists()) {
            return orders;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 3) {
                    throw new IllegalArgumentException("bad order line: " + line);
                }
                int id = Integer.parseInt(parts[0].trim());
                OrderStatus status = OrderStatus.valueOf(parts[1].trim());

                List<OrderItem> items = new ArrayList<>();
                for (String itemText : parts[2].split(";")) {
                    String[] f = itemText.split(":");
                    if (f.length != 3) {
                        throw new IllegalArgumentException("bad item: " + itemText);
                    }
                    items.add(new OrderItem(
                            Integer.parseInt(f[0].trim()),
                            Integer.parseInt(f[1].trim()),
                            Double.parseDouble(f[2].trim())));
                }
                orders.add(new Order(id, status, items));
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Warning: " + ordersFile
                    + " is unreadable or corrupted (" + e.getMessage()
                    + "). Starting with no order history.");
            return new ArrayList<>();
        }
        return orders;
    }
}