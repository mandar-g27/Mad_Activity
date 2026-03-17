package in.edu.vpt.activity;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static List<Product> cartItems = new ArrayList<>();

    public static void addProduct(Product product) {
        cartItems.add(product);
    }

    public static void removeProduct(int index) {
        if (index >= 0 && index < cartItems.size()) {
            cartItems.remove(index);
        }
    }

    public static List<Product> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public static double getTotalPrice() {
        double total = 0;
        for (Product p : cartItems) {
            total += p.getPrice();
        }
        return total;
    }

    public static void clearCart() {
        cartItems.clear();
    }
}