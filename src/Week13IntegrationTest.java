import java.util.List;

public class Week13IntegrationTest {

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;

    // =====================================================
    // TEST RESULT
    // =====================================================

    private static void testResult(
            String testName,
            boolean result) {

        totalTests++;

        if (result) {

            passedTests++;

            System.out.println(
                    "[PASS] " + testName
            );

        } else {

            failedTests++;

            System.out.println(
                    "[FAIL] " + testName
            );
        }
    }

    // =====================================================
    // TEST 1
    // PRODUCT -> CART
    // =====================================================

    private static void testProductToCart() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);

        boolean result =
                cart.getItems().size() == 1
                        && cart.getItems()
                        .get(0)
                        .getProduct()
                        .getId()
                        .equals("P001");

        testResult(
                "Product to Cart integration",
                result
        );
    }

    // =====================================================
    // TEST 2
    // MULTIPLE PRODUCTS -> CART
    // =====================================================

    private static void testMultipleProductsToCart() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);
        cart.addProduct(bread);

        boolean result =
                cart.getItems().size() == 2
                        && cart.calculateTotal() == 90.0;

        testResult(
                "Multiple Products to Cart integration",
                result
        );
    }

    // =====================================================
    // TEST 3
    // CART -> CHECKOUT
    // =====================================================

    private static void testCartToCheckout() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);

        boolean result =
                !Checkout.isCartEmpty(cart)
                        && Checkout.getTotal(cart) == 50.0;

        testResult(
                "Cart to Checkout integration",
                result
        );
    }

    // =====================================================
    // TEST 4
    // CART -> PURCHASE
    // =====================================================

    private static void testCartToPurchase() {

        Customer customer = new Customer(
                1,
                "Shivani",
                "9876543210",
                "shivani@gmail.com",
                "Bangalore"
        );

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);

        Purchase purchase =
                new Purchase(
                        200,
                        customer,
                        "UPI"
                );

        for (CartItem item : cart.getItems()) {

            Product product =
                    item.getProduct();

            purchase.addProduct(product);
        }

        boolean result =
                purchase.getTotalAmount()
                        == cart.calculateTotal();

        testResult(
                "Cart to Purchase integration",
                result
        );
    }

    // =====================================================
    // TEST 5
    // CUSTOMER + CART -> PURCHASE
    // =====================================================

    private static void testCustomerPurchaseIntegration() {

        Customer customer = new Customer(
                1,
                "Shivani",
                "9876543210",
                "shivani@gmail.com",
                "Bangalore"
        );

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Cart cart = new Cart();

        cart.addProduct(bread);

        Purchase purchase =
                new Purchase(
                        201,
                        customer,
                        "UPI"
                );

        for (CartItem item : cart.getItems()) {

            purchase.addProduct(
                    item.getProduct()
            );
        }

        boolean result =
                purchase.getTotalAmount() == 40.0
                        && purchase.toString()
                        .contains("Shivani");

        testResult(
                "Customer + Cart + Purchase integration",
                result
        );
    }

    // =====================================================
    // TEST 6
    // PURCHASE -> RECOMMENDATION ENGINE
    // =====================================================

    private static void testPurchaseToRecommendation() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        List<Product> purchaseHistory =
                new java.util.ArrayList<>();

        purchaseHistory.add(milk);

        List<Product> shoppingBasket =
                new java.util.ArrayList<>();

        shoppingBasket.add(bread);

        Product[] availableProducts = {

                milk,

                bread,

                new Product(
                        "P003",
                        "Soap",
                        35.0,
                        100.0,
                        30,
                        "123456789012345"
                )
        };

        RecommendationEngine engine =
                new RecommendationEngine(
                        "Bangalore",
                        "Family",
                        "Winter"
                );

        List<Product> recommendations =
                engine.generateRecommendations(
                        purchaseHistory,
                        shoppingBasket,
                        availableProducts
                );

        boolean result =
                recommendations != null
                        && recommendations.size() > 0;

        testResult(
                "Purchase to Recommendation Engine integration",
                result
        );
    }

    // =====================================================
    // TEST 7
    // CART -> RECOMMENDATION ENGINE
    // =====================================================

    private static void testCartToRecommendation() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);

        List<Product> shoppingBasket =
                new java.util.ArrayList<>();

        for (CartItem item : cart.getItems()) {

            shoppingBasket.add(
                    item.getProduct()
            );
        }

        Product[] availableProducts = {

                milk,

                new Product(
                        "P002",
                        "Bread",
                        40.0,
                        400.0,
                        15,
                        "923123424327"
                ),

                new Product(
                        "P003",
                        "Soap",
                        35.0,
                        100.0,
                        30,
                        "123456789012345"
                )
        };

        RecommendationEngine engine =
                new RecommendationEngine(
                        "Bangalore",
                        "Family",
                        "Winter"
                );

        List<Product> recommendations =
                engine.generateRecommendations(
                        shoppingBasket,
                        shoppingBasket,
                        availableProducts
                );

        boolean result =
                recommendations != null;

        testResult(
                "Cart to Recommendation Engine integration",
                result
        );
    }

    // =====================================================
    // TEST 8
    // WEIGHT VERIFICATION
    // =====================================================

    private static void testWeightVerification() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        boolean result =
                WeightVerifier.verify(
                        milk,
                        500.0
                );

        testResult(
                "Product to Weight Verification integration",
                result
        );
    }

    // =====================================================
    // TEST 9
    // WEIGHT -> CHECKOUT
    // =====================================================

    private static void testWeightAndCheckout() {

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Cart cart = new Cart();

        cart.addProduct(bread);

        boolean weightVerified =
                WeightVerifier.verify(
                        bread,
                        400.0
                );

        boolean checkoutReady =
                !Checkout.isCartEmpty(cart)
                        && Checkout.getTotal(cart) == 40.0;

        boolean result =
                weightVerified
                        && checkoutReady;

        testResult(
                "Weight Verification to Checkout integration",
                result
        );
    }

    // =====================================================
    // TEST 10
    // COMPLETE PURCHASE FLOW
    // =====================================================

    private static void testCompletePurchaseFlow() {

        Customer customer = new Customer(
                1,
                "Shivani",
                "9876543210",
                "shivani@gmail.com",
                "Bangalore"
        );

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Cart cart = new Cart();

        cart.addProduct(milk);

        boolean cartValid =
                !cart.isEmpty();

        boolean weightValid =
                WeightVerifier.verify(
                        milk,
                        500.0
                );

        Purchase purchase =
                new Purchase(
                        202,
                        customer,
                        "UPI"
                );

        for (CartItem item :
                cart.getItems()) {

            purchase.addProduct(
                    item.getProduct()
            );
        }

        boolean purchaseValid =
                purchase.getTotalAmount()
                        == cart.calculateTotal();

        boolean result =
                cartValid
                        && weightValid
                        && purchaseValid;

        testResult(
                "Complete Product to Cart to Weight to Purchase flow",
                result
        );
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        System.out.println(
                "========================================"
        );

        System.out.println(
                "       SMART RETAIL SYSTEM"
        );

        System.out.println(
                "       WEEK 13 - INTEGRATION TESTING"
        );

        System.out.println(
                "========================================"
        );

        System.out.println();

        // Product -> Cart
        testProductToCart();

        // Multiple Products -> Cart
        testMultipleProductsToCart();

        // Cart -> Checkout
        testCartToCheckout();

        // Cart -> Purchase
        testCartToPurchase();

        // Customer + Cart -> Purchase
        testCustomerPurchaseIntegration();

        // Purchase -> Recommendation Engine
        testPurchaseToRecommendation();

        // Cart -> Recommendation Engine
        testCartToRecommendation();

        // Product -> Weight Verification
        testWeightVerification();

        // Weight -> Checkout
        testWeightAndCheckout();

        // Complete Flow
        testCompletePurchaseFlow();

        // =================================================
        // SUMMARY
        // =================================================

        System.out.println();

        System.out.println(
                "========================================"
        );

        System.out.println(
                "       INTEGRATION TEST SUMMARY"
        );

        System.out.println(
                "========================================"
        );

        System.out.println(
                "Total Tests  : " + totalTests
        );

        System.out.println(
                "Passed       : " + passedTests
        );

        System.out.println(
                "Failed       : " + failedTests
        );

        System.out.println(
                "========================================"
        );

        if (failedTests == 0) {

            System.out.println(
                    "INTEGRATION TESTING STATUS : ALL TESTS PASSED"
            );

        } else {

            System.out.println(
                    "INTEGRATION TESTING STATUS : FAILURES FOUND"
            );
        }

        System.out.println(
                "========================================"
        );

        System.out.println();

        System.out.println(
                "WEEK 13 INTEGRATION TESTING COMPLETED"
        );
    }
}