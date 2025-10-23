package mystore.mystorecodes;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product("Apple", 1.5);
        Product milk = new Product("Milk", 2.0);

        Cart cart = new Cart();
        cart.addProduct(apple);
        cart.addProduct(milk);

        cart.showCart();
    }
}
