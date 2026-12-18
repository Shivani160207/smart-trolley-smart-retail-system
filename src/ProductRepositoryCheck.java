public class ProductRepositoryCheck {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" PRODUCT REPOSITORY CHECK");
        System.out.println("=================================");

        ProductRepository repository =
                new ProductRepository();

        Product product =
                repository.findProduct("P001");

        if (product == null) {

            System.out.println(
                    "RESULT: PRODUCT NOT FOUND"
            );

        } else {

            System.out.println(
                    "RESULT: PRODUCT FOUND"
            );

            System.out.println(
                    "ID      : " + product.getId()
            );

            System.out.println(
                    "Name    : " + product.getName()
            );

            System.out.println(
                    "Price   : " + product.getPrice()
            );

            System.out.println(
                    "Weight  : " + product.getWeight()
            );

            System.out.println(
                    "Stock   : " + product.getStock()
            );

            System.out.println(
                    "Barcode : " + product.getBarcode()
            );
        }

        System.out.println("=================================");
        System.out.println(" REPOSITORY CHECK END");
        System.out.println("=================================");
    }
}