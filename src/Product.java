public class Product {

    private String id;
    private String name;
    private double price;
    private double weight;
    private int stock;
    private String barcode;

    public Product(
            String id,
            String name,
            double price,
            double weight,
            int stock,
            String barcode) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.stock = stock;
        this.barcode = barcode;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getWeight() {
        return weight;
    }

    public int getStock() {
        return stock;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", weight=" + weight +
                ", stock=" + stock +
                ", barcode='" + barcode + '\'' +
                '}';
    }
}