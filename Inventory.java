import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {
    private final List<Product> products = new ArrayList<>();

    public boolean addProduct(Product product) {
        if (findById(product.getId()) != null) {
            return false;
        }
        products.add(product);
        return true;
    }

    public Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Read-only view, used by FileStorage when saving.
    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in the catalog yet.");
            return;
        }
        System.out.println("---- Product Catalog ----");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}