public class WeightVerifier {

    private static final double TOLERANCE_PERCENT = 0.05;

    public static boolean verify(Product product, double actualWeight) {
        if (product == null || actualWeight < 0) {
            return false;
        }

        double expectedWeight = product.getWeight();
        double tolerance = expectedWeight * TOLERANCE_PERCENT;

        return actualWeight >= expectedWeight - tolerance
                && actualWeight <= expectedWeight + tolerance;
    }

    public static String getMessage(Product product, double actualWeight) {
        if (product == null) {
            return "No product selected.";
        }

        if (actualWeight < 0) {
            return "Invalid weight.";
        }

        double expected = product.getWeight();
        double tolerance = expected * TOLERANCE_PERCENT;

        if (verify(product, actualWeight)) {
            return String.format(
                    "Weight verified ✓  (Expected %.2fg, Actual %.2fg)",
                    expected, actualWeight
            );
        }

        return String.format(
                "Weight mismatch ✗  (Expected %.2fg ± %.2fg, Actual %.2fg)",
                expected, tolerance, actualWeight
        );
    }
}
