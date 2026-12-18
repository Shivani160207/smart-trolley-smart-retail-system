import java.util.ArrayList;
import java.util.List;

public class Week13BugTest {

    static int totalTests = 0;
    static int passedTests = 0;
    static int failedTests = 0;

    static void test(String name, boolean result) {

        totalTests++;

        if (result) {
            passedTests++;
            System.out.println("[PASS] " + name);
        } else {
            failedTests++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       SMART RETAIL SYSTEM");
        System.out.println("       WEEK 13 - BUG TESTING");
        System.out.println("========================================");
        System.out.println();

        // -------------------------------------------------
        // TEST 1 - SINGLE PRODUCT TOTAL
        // -------------------------------------------------

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart1 = new Cart();
        cart1.addProduct(milk);

        test(
                "Single Product Total",
                cart1.calculateTotal() == 50.0
        );

        // -------------------------------------------------
        // TEST 2 - MULTIPLE PRODUCTS
        // -------------------------------------------------

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Product soap = new Product(
                "P003",
                "Soap",
                35.0,
                100.0,
                30,
                "123456789012345"
        );

        Cart cart2 = new Cart();

        cart2.addProduct(milk);
        cart2.addProduct(bread);
        cart2.addProduct(soap);

        test(
                "Multiple Product Total",
                cart2.calculateTotal() == 125.0
        );

        // -------------------------------------------------
        // TEST 3 - QUANTITY
        // -------------------------------------------------

        Cart cart3 = new Cart();

        cart3.addProduct(milk);
        cart3.addProduct(milk);

        test(
                "Product Quantity Calculation",
                cart3.calculateTotal() == 100.0
        );

        // -------------------------------------------------
        // TEST 4 - EMPTY CART
        // -------------------------------------------------

        Cart cart4 = new Cart();

        test(
                "Empty Cart Total",
                cart4.calculateTotal() == 0.0
        );

        // -------------------------------------------------
        // TEST 5 - EMPTY CART CHECKOUT
        // -------------------------------------------------

        test(
                "Empty Cart Checkout",
                Checkout.isCartEmpty(cart4)
                        && Checkout.getTotal(cart4) == 0.0
        );

        // -------------------------------------------------
        // TEST 6 - PURCHASE TOTAL
        // -------------------------------------------------

        Customer customer = new Customer(
                1,
                "Shivani",
                "9876543210",
                "shivani@gmail.com",
                "Bangalore"
        );

        Purchase purchase =
                new Purchase(
                        500,
                        customer,
                        "UPI"
                );

        purchase.addProduct(milk);
        purchase.addProduct(bread);

        test(
                "Purchase Total Calculation",
                purchase.getTotalAmount() == 90.0
        );

        // -------------------------------------------------
        // TEST 7 - CORRECT WEIGHT
        // -------------------------------------------------

        test(
                "Correct Weight Verification",
                WeightVerifier.verify(
                        milk,
                        500.0
                )
        );

        // -------------------------------------------------
        // TEST 8 - INCORRECT WEIGHT
        // -------------------------------------------------

        test(
                "Incorrect Weight Detection",
                !WeightVerifier.verify(
                        milk,
                        1000.0
                )
        );

        // -------------------------------------------------
        // TEST 9 - RECOMMENDATION ENGINE
        // -------------------------------------------------

        List<Product> history =
                new ArrayList<Product>();

        history.add(milk);

        List<Product> basket =
                new ArrayList<Product>();

        basket.add(bread);

        Product[] availableProducts = {
                milk,
                bread,
                soap
        };

        RecommendationEngine engine =
                new RecommendationEngine(
                        "Bangalore",
                        "Family",
                        "Winter"
                );

        List<Product> recommendations =
                engine.generateRecommendations(
                        history,
                        basket,
                        availableProducts
                );

        test(
                "Recommendation Engine Output",
                recommendations != null
                        && recommendations.size() > 0
        );

        // -------------------------------------------------
        // TEST 10 - COMPLETE TRANSACTION
        // -------------------------------------------------

        Cart finalCart = new Cart();

        finalCart.addProduct(milk);

        Purchase finalPurchase =
                new Purchase(
                        501,
                        customer,
                        "UPI"
                );

        finalPurchase.addProduct(milk);

        boolean completeFlow =
                !finalCart.isEmpty()
                        && finalCart.calculateTotal() == 50.0
                        && WeightVerifier.verify(
                        milk,
                        500.0
                )
                        && finalPurchase.getTotalAmount() == 50.0;

        test(
                "Complete Retail Transaction Flow",
                completeFlow
        );

        // -------------------------------------------------
        // SUMMARY
        // -------------------------------------------------

        System.out.println();

        System.out.println("========================================");
        System.out.println("          BUG TEST SUMMARY");
        System.out.println("========================================");

        System.out.println(
                "Total Tests  : " + totalTests
        );

        System.out.println(
                "Passed       : " + passedTests
        );

        System.out.println(
                "Failed       : " + failedTests
        );

        System.out.println("========================================");

        if (failedTests == 0) {

            System.out.println(
                    "BUG TESTING STATUS : NO BUGS DETECTED"
            );

        } else {

            System.out.println(
                    "BUG TESTING STATUS : BUGS DETECTED"
            );
        }

        System.out.println("========================================");

        System.out.println();

        System.out.println(
                "WEEK 13 BUG TESTING COMPLETED"
        );
    }
}