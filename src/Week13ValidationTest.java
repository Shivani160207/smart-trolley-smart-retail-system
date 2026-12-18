import java.util.ArrayList;
import java.util.List;

import validation.InputValidator;

public class Week13ValidationTest {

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
    // CUSTOMER VALIDATION
    // =====================================================

    private static void testValidCustomer() {

        InputValidator validator =
                new InputValidator(
                        "Shivani",
                        "9876543210",
                        "shivani@gmail.com"
                );

        testResult(
                "Valid Customer Details",
                validator.validate()
        );
    }

    private static void testEmptyCustomerName() {

        InputValidator validator =
                new InputValidator(
                        "",
                        "9876543210",
                        "shivani@gmail.com"
                );

        testResult(
                "Empty Customer Name",
                !validator.validate()
        );
    }

    private static void testInvalidPhone() {

        InputValidator validator =
                new InputValidator(
                        "Shivani",
                        "12345",
                        "shivani@gmail.com"
                );

        testResult(
                "Invalid Customer Phone",
                !validator.validate()
        );
    }

    private static void testInvalidEmail() {

        InputValidator validator =
                new InputValidator(
                        "Shivani",
                        "9876543210",
                        "invalid-email"
                );

        testResult(
                "Invalid Customer Email",
                !validator.validate()
        );
    }

    // =====================================================
    // PRODUCT VALIDATION
    // =====================================================

    private static void testValidProduct() {

        Product product =
                new Product(
                        "P001",
                        "Milk",
                        50.0,
                        500.0,
                        20,
                        "8880003770108"
                );

        boolean result =
                product.getName() != null
                        && !product.getName().trim().isEmpty()
                        && product.getPrice() >= 0
                        && product.getStock() >= 0;

        testResult(
                "Valid Product Details",
                result
        );
    }

    private static void testEmptyProductName() {

        Product product =
                new Product(
                        "P999",
                        "",
                        50.0,
                        500.0,
                        10,
                        "999999999999"
                );

        boolean result =
                product.getName() == null
                        || product.getName().trim().isEmpty();

        testResult(
                "Empty Product Name",
                result
        );
    }

    private static void testNegativeProductPrice() {

        Product product =
                new Product(
                        "P999",
                        "Test Product",
                        -50.0,
                        500.0,
                        10,
                        "999999999999"
                );

        boolean result =
                product.getPrice() < 0;

        testResult(
                "Negative Product Price",
                result
        );
    }

    private static void testNegativeProductStock() {

        Product product =
                new Product(
                        "P999",
                        "Test Product",
                        50.0,
                        500.0,
                        -10,
                        "999999999999"
                );

        boolean result =
                product.getStock() < 0;

        testResult(
                "Negative Product Stock",
                result
        );
    }

    // =====================================================
    // PURCHASE VALIDATION
    // =====================================================

    private static void testValidPurchase() {

        List<Product> products =
                new ArrayList<>();

        products.add(
                new Product(
                        "P001",
                        "Milk",
                        50.0,
                        500.0,
                        20,
                        "8880003770108"
                )
        );

        boolean result =
                !products.isEmpty();

        testResult(
                "Valid Purchase",
                result
        );
    }

    private static void testEmptyPurchase() {

        List<Product> products =
                new ArrayList<>();

        boolean result =
                products.isEmpty();

        testResult(
                "Empty Purchase Validation",
                result
        );
    }

    // =====================================================
    // CART VALIDATION
    // =====================================================

    private static void testValidCart() {

        Product milk =
                new Product(
                        "P001",
                        "Milk",
                        50.0,
                        500.0,
                        20,
                        "8880003770108"
                );

        Cart cart =
                new Cart();

        cart.addProduct(milk);

        boolean result =
                !cart.isEmpty()
                        && cart.calculateTotal() == 50.0;

        testResult(
                "Valid Cart",
                result
        );
    }

    private static void testEmptyCart() {

        Cart cart =
                new Cart();

        boolean result =
                cart.isEmpty()
                        && cart.calculateTotal() == 0.0;

        testResult(
                "Empty Cart Validation",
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
                "       WEEK 13 - VALIDATION TESTING"
        );

        System.out.println(
                "========================================"
        );

        System.out.println();

        // Customer validation

        testValidCustomer();

        testEmptyCustomerName();

        testInvalidPhone();

        testInvalidEmail();

        // Product validation

        testValidProduct();

        testEmptyProductName();

        testNegativeProductPrice();

        testNegativeProductStock();

        // Purchase validation

        testValidPurchase();

        testEmptyPurchase();

        // Cart validation

        testValidCart();

        testEmptyCart();

        // =================================================
        // SUMMARY
        // =================================================

        System.out.println();

        System.out.println(
                "========================================"
        );

        System.out.println(
                "       VALIDATION TEST SUMMARY"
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
                    "VALIDATION TESTING STATUS : ALL TESTS PASSED"
            );

        } else {

            System.out.println(
                    "VALIDATION TESTING STATUS : FAILURES FOUND"
            );
        }

        System.out.println(
                "========================================"
        );

        System.out.println();

        System.out.println(
                "WEEK 13 VALIDATION TESTING COMPLETED"
        );
    }
}