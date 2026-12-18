import java.util.ArrayList;
import java.util.List;

public class Week12Demo {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   SMART RETAIL SYSTEM");
        System.out.println("   WEEK 12 - MODULE V");
        System.out.println("   RECOMMENDATION ENGINE");
        System.out.println("=================================");

        // -------------------------------------
        // AVAILABLE PRODUCTS
        // -------------------------------------

        Product milk =
                new Product(
                        "P001",
                        "Milk",
                        50.0,
                        500.0,
                        20,
                        "8880003770108"
                );

        Product bread =
                new Product(
                        "P002",
                        "Bread",
                        40.0,
                        400.0,
                        15,
                        "923123424327"
                );

        Product soap =
                new Product(
                        "P003",
                        "Soap",
                        35.0,
                        100.0,
                        30,
                        "123456789012345"
                );

        Product[] availableProducts = {
                milk,
                bread,
                soap
        };

        // -------------------------------------
        // PURCHASE HISTORY
        // -------------------------------------

        List<Product> purchaseHistory =
                new ArrayList<>();

        purchaseHistory.add(milk);

        // -------------------------------------
        // CURRENT SHOPPING BASKET
        // -------------------------------------

        List<Product> shoppingBasket =
                new ArrayList<>();

        shoppingBasket.add(bread);

        // -------------------------------------
        // CUSTOMER INFORMATION
        // -------------------------------------

        String customerLocation =
                "Bangalore";

        String customerType =
                "Family";

        String season =
                "Winter";

        System.out.println(
                "\nCUSTOMER INFORMATION"
        );

        System.out.println(
                "Location: " +
                        customerLocation
        );

        System.out.println(
                "Customer Type: " +
                        customerType
        );

        System.out.println(
                "Season: " +
                        season
        );

        // -------------------------------------
        // PURCHASE HISTORY
        // -------------------------------------

        System.out.println(
                "\nPURCHASE HISTORY"
        );

        for (Product product :
                purchaseHistory) {

            System.out.println(
                    "- " +
                            product.getName()
            );
        }

        // -------------------------------------
        // SHOPPING BASKET
        // -------------------------------------

        System.out.println(
                "\nCURRENT SHOPPING BASKET"
        );

        for (Product product :
                shoppingBasket) {

            System.out.println(
                    "- " +
                            product.getName()
            );
        }

        // -------------------------------------
        // RECOMMENDATION ENGINE
        // -------------------------------------

        RecommendationEngine engine =
                new RecommendationEngine(
                        customerLocation,
                        customerType,
                        season
                );

        List<Product> recommendations =
                engine.generateRecommendations(
                        purchaseHistory,
                        shoppingBasket,
                        availableProducts
                );

        // -------------------------------------
        // DISPLAY RESULTS
        // -------------------------------------

        engine.displayRecommendations(
                recommendations
        );

        System.out.println(
                "\nTotal Recommendations: " +
                        recommendations.size()
        );

        System.out.println(
                "\n================================="
        );

        System.out.println(
                "   WEEK 12 DEMO COMPLETED"
        );

        System.out.println(
                "================================="
        );
    }
}