public class FinalWeightVerifier {

    public static boolean verify(
            Product product,
            double actualWeight) {

        return WeightVerifier.verify(
                product,
                actualWeight
        );
    }

    public static void main(String[] args) {
        Product product = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        System.out.println(
                "Expected 500g, Actual 505g: "
                        + verify(product, 505.0)
        );

        System.out.println(
                "Expected 500g, Actual 600g: "
                        + verify(product, 600.0)
        );
    }
}
