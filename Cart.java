package mystore.mystorecodes;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void showCart() {
        System.out.println("Products in cart:");
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Total price: $" + getTotalPrice());
    }
}
