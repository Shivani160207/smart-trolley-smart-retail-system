import java.util.ArrayList;
import java.util.List;

public class Purchase {

    private int purchaseId;
    private Customer customer;
    private List<Product> products;
    private double totalAmount;
    private String paymentMethod;

    public Purchase() {
        products = new ArrayList<>();
    }

    public Purchase(
            int purchaseId,
            Customer customer,
            String paymentMethod) {

        this.purchaseId = purchaseId;
        this.customer = customer;
        this.paymentMethod = paymentMethod;
        this.products = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public void addProduct(Product product) {

        if (product == null) {
            return;
        }

        products.add(product);
        totalAmount += product.getPrice();
    }

    public void removeProduct(Product product) {

        if (product == null) {
            return;
        }

        if (products.remove(product)) {
            totalAmount -= product.getPrice();
        }
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "Purchase{" +
                "purchaseId=" + purchaseId +
                ", customer=" + customer +
                ", products=" + products.size() +
                ", totalAmount=" + totalAmount +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}