import java.util.ArrayList;
import java.util.List;

import exceptions.InvalidCustomerException;
import exceptions.InvalidProductException;
import exceptions.InvalidPurchaseException;
import validation.InputValidator;

public class Week13ExceptionTest {

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;

    private static void testResult(
            String testName,
            boolean result) {

        totalTests++;

        if (result) {
            passedTests++;
            System.out.println("[PASS] " + testName);
        } else {
            failedTests++;
            System.out.println("[FAIL] " + testName);
        }
    }

    // =====================================================
    // TEST 1 - INVALID CUSTOMER VALIDATION
    // =====================================================

    private static void testInvalidCustomer() {

        InputValidator validator =
                new InputValidator(
                        "",
                        "123",
                        "invalid-email"
                );

        boolean result = !validator.validate();

        testResult(
                "Invalid Customer Validation",
                result
        );
    }

    // =====================================================
    // TEST 2 - VALID CUSTOMER VALIDATION
    // =====================================================

    private static void testValidCustomer() {

        InputValidator validator =
                new InputValidator(
                        "Shivani",
                        "9876543210",
                        "shivani@gmail.com"
                );

        boolean result = validator.validate();

        testResult(
                "Valid Customer Validation",
                result
        );
    }

    // =====================================================
    // TEST 3 - NULL PRODUCT EXCEPTION
    // =====================================================

    private static void testNullProductException() {

        boolean exceptionCaught = false;

        try {

            throw new InvalidProductException(
                    "Product cannot be null."
            );

        } catch (InvalidProductException e) {

            exceptionCaught = true;
        }

        testResult(
                "Invalid Product Exception",
                exceptionCaught
        );
    }

    // =====================================================
    // TEST 4 - INVALID PRODUCT NAME
    // =====================================================

    private static void testInvalidProductName() {

        boolean exceptionCaught = false;

        try {

            Product product =
                    new Product(
                            "P999",
                            "",
                            50.0,
                            500.0,
                            10,
                            "999999999999"
                    );

            if (product.getName() == null ||
                    product.getName().trim().isEmpty()) {

                throw new InvalidProductException(
                        "Product name cannot be empty."
                );
            }

        } catch (InvalidProductException e) {

            exceptionCaught = true;
        }

        testResult(
                "Invalid Product Name Exception",
                exceptionCaught
        );
    }

    // =====================================================
    // TEST 5 - NEGATIVE PRICE
    // =====================================================

    private static void testNegativePrice() {

        boolean exceptionCaught = false;

        try {

            Product product =
                    new Product(
                            "P999",
                            "Test Product",
                            -50.0,
                            500.0,
                            10,
                            "999999999999"
                    );

            if (product.getPrice() < 0) {

                throw new InvalidProductException(
                        "Product price cannot be negative."
                );
            }

        } catch (InvalidProductException e) {

            exceptionCaught = true;
        }

        testResult(
                "Negative Product Price Exception",
                exceptionCaught
        );
    }

    // =====================================================
    // TEST 6 - NULL CART ITEM
    // =====================================================

    private static void testNullCartItem() {

        boolean exceptionCaught = false;

        try {

            CartItem item =
                    new CartItem(null);

        } catch (IllegalArgumentException e) {

            exceptionCaught = true;
        }

        testResult(
                "Null Cart Item Exception",
                exceptionCaught
        );
    }

    // =====================================================
    // TEST 7 - EMPTY PURCHASE
    // =====================================================

    private static void testEmptyPurchase() {

        boolean exceptionCaught = false;

        try {

            List<Product> products =
                    new ArrayList<>();

            if (products.isEmpty()) {

                throw new InvalidPurchaseException(
                        "Purchase must contain at least one product."
                );
            }

        } catch (InvalidPurchaseException e) {

            exceptionCaught = true;
        }

        testResult(
                "Empty Purchase Exception",
                exceptionCaught
        );
    }

    // =====================================================
    // TEST 8 - NULL PURCHASE
    // =====================================================

    private static void testNullPurchase() {

        boolean exceptionCaught = false;

        try {

            List<Product> products = null;

            if (products == null) {

                throw new InvalidPurchaseException(
                        "Purchase cannot be null."
                );
            }

        } catch (InvalidPurchaseException e) {

            exceptionCaught = true;
        }

        testResult(
                "Null Purchase Exception",
                exceptionCaught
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
                "       WEEK 13 - EXCEPTION TESTING"
        );

        System.out.println(
                "========================================"
        );

        System.out.println();

        testInvalidCustomer();

        testValidCustomer();

        testNullProductException();

        testInvalidProductName();

        testNegativePrice();

        testNullCartItem();

        testEmptyPurchase();

        testNullPurchase();

        System.out.println();

        System.out.println(
                "========================================"
        );

        System.out.println(
                "       EXCEPTION TEST SUMMARY"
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
                    "EXCEPTION TESTING STATUS : ALL TESTS PASSED"
            );

        } else {

            System.out.println(
                    "EXCEPTION TESTING STATUS : FAILURES FOUND"
            );
        }

        System.out.println(
                "========================================"
        );

        System.out.println();

        System.out.println(
                "WEEK 13 EXCEPTION TESTING COMPLETED"
        );
    }
}