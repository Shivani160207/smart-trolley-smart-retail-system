import java.util.ArrayList;
import java.util.List;

public class Week13UnitTest {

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
    // TEST 1 - PRODUCT
    // =====================================================

    private static void testProductCreation() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        boolean result =
                milk != null
                        && "P001".equals(milk.getId())
                        && "Milk".equals(milk.getName())
                        && milk.getPrice() == 50.0
                        && milk.getWeight() == 500.0
                        && milk.getStock() == 20
                        && "8880003770108".equals(
                        milk.getBarcode()
                );

        testResult(
                "Product object creation",
                result
        );
    }

    // =====================================================
    // TEST 2 - CUSTOMER
    // =====================================================

    private static void testCustomerCreation() {

        Customer customer = new Customer(
                1,
                "Shivani",
                "9876543210",
                "shivani@gmail.com",
                "Bangalore"
        );

        boolean result =
                customer != null
                        && customer.toString().contains(
                        "Shivani"
                )
                        && customer.toString().contains(
                        "Bangalore"
                );

        testResult(
                "Customer object creation",
                result
        );
    }

    // =====================================================
    // TEST 3 - CART CREATION
    // =====================================================

    private static void testCartCreation() {

        Cart cart = new Cart();

        boolean result =
                cart != null
                        && cart.getItems() != null
                        && cart.getItems().isEmpty();

        testResult(
                "Empty Cart creation",
                result
        );
    }

    // =====================================================
    // TEST 4 - ADD PRODUCT TO CART
    // =====================================================

    private static void testAddProductToCart() {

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
                        .getName()
                        .equals("Milk");

        testResult(
                "Add product to cart",
                result
        );
    }

    // =====================================================
    // TEST 5 - CART QUANTITY
    // =====================================================

    private static void testCartQuantity() {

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
        cart.addProduct(milk);

        boolean result =
                cart.getItems().size() == 1
                        && cart.getItems()
                        .get(0)
                        .getQuantity() == 2;

        testResult(
                "Cart quantity increase",
                result
        );
    }

    // =====================================================
    // TEST 6 - CART TOTAL
    // =====================================================

    private static void testCartTotal() {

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

        double total =
                cart.calculateTotal();

        boolean result =
                total == 90.0;

        testResult(
                "Cart total calculation",
                result
        );
    }

    // =====================================================
    // TEST 7 - CART ITEM TOTAL
    // =====================================================

    private static void testCartItemTotal() {

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        CartItem item =
                new CartItem(milk);

        item.increaseQuantity();

        double total =
                item.getTotalPrice();

        boolean result =
                item.getQuantity() == 2
                        && total == 100.0;

        testResult(
                "CartItem quantity and total",
                result
        );
    }

    // =====================================================
    // TEST 8 - PURCHASE
    // =====================================================

    private static void testPurchase() {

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

        Purchase purchase =
                new Purchase(
                        100,
                        customer,
                        "UPI"
                );

        purchase.addProduct(milk);

        boolean result =
                purchase.getTotalAmount() == 50.0;

        testResult(
                "Purchase total calculation",
                result
        );
    }

    // =====================================================
    // TEST 9 - PURCHASE MULTIPLE PRODUCTS
    // =====================================================

    private static void testMultiplePurchaseProducts() {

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

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Purchase purchase =
                new Purchase(
                        101,
                        customer,
                        "UPI"
                );

        purchase.addProduct(milk);
        purchase.addProduct(bread);

        boolean result =
                purchase.getTotalAmount() == 90.0;

        testResult(
                "Purchase with multiple products",
                result
        );
    }

    // =====================================================
    // TEST 10 - RECOMMENDATION ENGINE
    // =====================================================

    private static void testRecommendationEngine() {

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
                new ArrayList<>();

        purchaseHistory.add(milk);

        List<Product> shoppingBasket =
                new ArrayList<>();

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
                "Recommendation Engine generation",
                result
        );
    }

    // =====================================================
    // TEST 11 - EMPTY CART
    // =====================================================

    private static void testEmptyCartTotal() {

        Cart cart = new Cart();

        double total =
                cart.calculateTotal();

        boolean result =
                total == 0.0;

        testResult(
                "Empty cart total",
                result
        );
    }

    // =====================================================
    // TEST 12 - CHECKOUT EMPTY CART
    // =====================================================

    private static void testEmptyCheckout() {

        Cart cart = new Cart();

        boolean result =
                Checkout.isCartEmpty(cart);

        testResult(
                "Empty cart checkout validation",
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
                "       WEEK 13 - UNIT TESTING"
        );

        System.out.println(
                "========================================"
        );

        System.out.println();

        // Product
        testProductCreation();

        // Customer
        testCustomerCreation();

        // Cart
        testCartCreation();
        testAddProductToCart();
        testCartQuantity();
        testCartTotal();

        // CartItem
        testCartItemTotal();

        // Purchase
        testPurchase();
        testMultiplePurchaseProducts();

        // Recommendation Engine
        testRecommendationEngine();

        // Checkout
        testEmptyCartTotal();
        testEmptyCheckout();

        // =================================================
        // SUMMARY
        // =================================================

        System.out.println();

        System.out.println(
                "========================================"
        );

        System.out.println(
                "          UNIT TEST SUMMARY"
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
                    "UNIT TESTING STATUS : ALL TESTS PASSED"
            );

        } else {

            System.out.println(
                    "UNIT TESTING STATUS : FAILURES FOUND"
            );
        }

        System.out.println(
                "========================================"
        );

        System.out.println();
        System.out.println(
                "WEEK 13 UNIT TESTING COMPLETED"
        );
    }
}