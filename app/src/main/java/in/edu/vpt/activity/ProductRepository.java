package in.edu.vpt.activity;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static List<Product> products;

    static {
        products = new ArrayList<>();
        products.add(new Product("Wireless Headphones", 199.00, 4.8f, R.drawable.headphone, "Electronics"));
        products.add(new Product("Pro Smartwatch", 249.00, 4.7f, R.drawable.smartwatch, "Electronics"));
        products.add(new Product("Noise Cancelling Earbuds", 129.00, 4.5f, R.drawable.headphone, "Electronics"));
        products.add(new Product("Fitness Tracker", 89.00, 4.3f, R.drawable.smartwatch, "Electronics"));
        products.add(new Product("Premium Watch", 499.00, 4.9f, R.drawable.smartwatch, "Fashion"));
        products.add(new Product("Bluetooth Speaker", 79.00, 4.6f, R.drawable.headphone, "Electronics"));
    }

    public static List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public static List<Product> searchProducts(String query) {
        List<Product> filtered = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(product);
            }
        }
        return filtered;
    }
}