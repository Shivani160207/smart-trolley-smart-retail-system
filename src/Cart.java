import java.util.ArrayList;

public class Cart {

    private ArrayList<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    // Add product to cart
    public void addProduct(Product product) {

        if (product == null) {
            return;
        }

        // Check if product already exists
        for (CartItem item : items) {

            if (item.getProduct()
                    .getId()
                    .equals(product.getId())) {

                item.increaseQuantity();
                return;
            }
        }

        // Product not already in cart
        items.add(new CartItem(product));
    }

    // Remove product completely
    public void removeProduct(String productId) {

        if (productId == null) {
            return;
        }

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i)
                    .getProduct()
                    .getId()
                    .equals(productId)) {

                items.remove(i);
                return;
            }
        }
    }

    // Calculate total price
    public double calculateTotal() {

        double total = 0.0;

        for (CartItem item : items) {
            total += item.getTotalPrice();
        }

        return total;
    }

    // Get all cart items
    public ArrayList<CartItem> getItems() {
        return items;
    }

    // Get total number of products
    public int getItemCount() {

        int count = 0;

        for (CartItem item : items) {
            count += item.getQuantity();
        }

        return count;
    }

    // Check whether cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Clear entire cart
    public void clearCart() {
        items.clear();
    }

    // Display cart in console
    public void displayCart() {

        System.out.println("\n----- SHOPPING CART -----");

        if (items.isEmpty()) {

            System.out.println("Cart is empty.");

        } else {

            for (CartItem item : items) {

                Product product =
                        item.getProduct();

                System.out.println(
                        product.getName()
                                + " x "
                                + item.getQuantity()
                                + " - ₹"
                                + String.format(
                                "%.2f",
                                item.getTotalPrice()
                        )
                );
            }
        }

        System.out.println("-------------------------");

        System.out.println(
                "Total: ₹"
                        + String.format(
                        "%.2f",
                        calculateTotal()
                )
        );
    }
}