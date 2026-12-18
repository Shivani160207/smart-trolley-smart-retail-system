import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {

    private String customerLocation;
    private String customerType;
    private String season;

    public RecommendationEngine(
            String customerLocation,
            String customerType,
            String season) {

        this.customerLocation = customerLocation;
        this.customerType = customerType;
        this.season = season;
    }

    public List<Product> generateRecommendations(
            List<Product> purchaseHistory,
            List<Product> shoppingBasket,
            Product[] availableProducts) {

        List<Product> recommendations =
                new ArrayList<>();

        if (availableProducts == null) {
            return recommendations;
        }

        // -------------------------------------
        // PURCHASE HISTORY ANALYSIS
        // -------------------------------------

        if (purchaseHistory != null) {

            for (Product purchased : purchaseHistory) {

                if (purchased == null) {
                    continue;
                }

                for (Product product : availableProducts) {

                    if (product == null) {
                        continue;
                    }

                    if (product.getName()
                            .equalsIgnoreCase(
                                    purchased.getName())) {

                        addIfNotPresent(
                                recommendations,
                                product
                        );
                    }
                }
            }
        }

        // -------------------------------------
        // SHOPPING BASKET ANALYSIS
        // -------------------------------------

        if (shoppingBasket != null) {

            for (Product basketProduct :
                    shoppingBasket) {

                if (basketProduct == null) {
                    continue;
                }

                for (Product product :
                        availableProducts) {

                    if (product == null) {
                        continue;
                    }

                    if (product.getName()
                            .equalsIgnoreCase(
                                    basketProduct.getName())) {

                        addIfNotPresent(
                                recommendations,
                                product
                        );
                    }
                }
            }
        }

        // -------------------------------------
        // CUSTOMER TYPE
        // -------------------------------------

        if (customerType != null) {

            if (customerType
                    .equalsIgnoreCase("Family")) {

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Milk"
                );

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Bread"
                );
            }

            if (customerType
                    .equalsIgnoreCase("Individual")) {

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Soap"
                );
            }
        }

        // -------------------------------------
        // SEASON ANALYSIS
        // -------------------------------------

        if (season != null) {

            if (season.equalsIgnoreCase("Winter")) {

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Milk"
                );
            }

            if (season.equalsIgnoreCase("Summer")) {

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Soap"
                );
            }
        }

        // -------------------------------------
        // LOCATION ANALYSIS
        // -------------------------------------

        if (customerLocation != null) {

            if (customerLocation
                    .equalsIgnoreCase("Bangalore")) {

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Milk"
                );

                addProductByName(
                        recommendations,
                        availableProducts,
                        "Bread"
                );
            }
        }

        return recommendations;
    }

    private void addProductByName(
            List<Product> recommendations,
            Product[] products,
            String productName) {

        for (Product product : products) {

            if (product == null) {
                continue;
            }

            if (product.getName()
                    .equalsIgnoreCase(productName)) {

                addIfNotPresent(
                        recommendations,
                        product
                );
            }
        }
    }

    private void addIfNotPresent(
            List<Product> recommendations,
            Product product) {

        if (!recommendations.contains(product)) {
            recommendations.add(product);
        }
    }

    public void displayRecommendations(
            List<Product> recommendations) {

        System.out.println(
                "\nRECOMMENDATION ENGINE RESULTS"
        );

        if (recommendations == null ||
                recommendations.isEmpty()) {

            System.out.println(
                    "No recommendations available."
            );

            return;
        }

        for (Product product :
                recommendations) {

            System.out.println(
                    "- " +
                            product.getName() +
                            " - Rs." +
                            product.getPrice()
            );
        }
    }
}