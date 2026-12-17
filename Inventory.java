
import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final List<Product> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    // Add a product
    public boolean addProduct(Product product) {

        if (findById(product.getId()) != null) {
            return false;
        }

        products.add(product);
        return true;
    }

    // Find a product using ID
    public Product findById(int id) {

        for (Product p : products) {

            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Display all products
    public void listProducts() {

        if (products.isEmpty()) {
            System.out.println("No products in the catalog yet.");
            return;
        }

        System.out.println("\n---- Product Catalog ----");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
