
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();

    public static void main(String[] args) {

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
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    private static void printMenu() {

        System.out.println();
        System.out.println("===== Product Catalog =====");
        System.out.println("1) Add product");
        System.out.println("2) List products");
        System.out.println("3) Increase stock");
        System.out.println("4) Decrease stock");
        System.out.println("5) Exit");
    }

    private static void addProduct() {

        int id = readInt("Product ID: ");

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }

        double price = readDouble("Price: ");
        int stock = readInt("Initial stock: ");

        try {

            Product product = new Product(id, name, price, stock);

            if (inventory.addProduct(product)) {
                System.out.println("Added: " + name);
            } else {
                System.out.println("Error: Product ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void changeStock(boolean increase) {

        int id = readInt("Product ID: ");

        Product product = inventory.findById(id);

        if (product == null) {
            System.out.println("Error: Product not found.");
            return;
        }

        int amount = readInt("Amount: ");

        if (increase) {

            if (product.increaseStock(amount)) {
                System.out.println("Stock increased successfully.");
                System.out.println(product);
            } else {
                System.out.println("Error: Amount must be greater than 0.");
            }

        } else {

            if (product.decreaseStock(amount)) {
                System.out.println("Stock decreased successfully.");
                System.out.println(product);
            } else {
                System.out.println("Error: Invalid stock amount.");
            }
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
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
