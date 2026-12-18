import exceptions.InvalidCustomerException;
import exceptions.InvalidProductException;
import exceptions.InvalidPurchaseException;
import interfaces.Validatable;
import validation.InputValidator;

public class Week9Demo {

    // ==============================
    // CUSTOMER VALIDATION
    // ==============================

    public static void validateCustomer(
            String name,
            String phone,
            String email)
            throws InvalidCustomerException {

        InputValidator validator =
                new InputValidator(
                        name,
                        phone,
                        email
                );

        if (!validator.validate()) {
            throw new InvalidCustomerException(
                    "Invalid customer details."
            );
        }

        System.out.println(
                "Customer validation successful."
        );
    }


    // ==============================
    // PRODUCT VALIDATION
    // ==============================

    public static void validateProduct(
            Product product)
            throws InvalidProductException {

        if (product == null) {
            throw new InvalidProductException(
                    "Product cannot be null."
            );
        }

        if (product.getName() == null ||
                product.getName().trim().isEmpty()) {

            throw new InvalidProductException(
                    "Product name cannot be empty."
            );
        }

        if (product.getPrice() < 0) {
            throw new InvalidProductException(
                    "Product price cannot be negative."
            );
        }

        if (product.getStock() < 0) {
            throw new InvalidProductException(
                    "Product stock cannot be negative."
            );
        }

        System.out.println(
                "Product validation successful."
        );
    }


    // ==============================
    // PURCHASE VALIDATION
    // ==============================

    public static void validatePurchase(
            Purchase purchase)
            throws InvalidPurchaseException {

        if (purchase == null) {
            throw new InvalidPurchaseException(
                    "Purchase cannot be null."
            );
        }

        if (purchase.getProducts() == null ||
                purchase.getProducts().isEmpty()) {

            throw new InvalidPurchaseException(
                    "Purchase must contain at least one product."
            );
        }

        if (purchase.getTotalAmount() <= 0) {
            throw new InvalidPurchaseException(
                    "Purchase amount must be greater than zero."
            );
        }

        if (purchase.getPaymentMethod() == null ||
                purchase.getPaymentMethod().trim().isEmpty()) {

            throw new InvalidPurchaseException(
                    "Payment method cannot be empty."
            );
        }

        System.out.println(
                "Purchase validation successful."
        );
    }


    // ==============================
    // MAIN
    // ==============================

    public static void main(String[] args) {

        System.out.println(
                "================================="
        );

        System.out.println(
                "   SMART RETAIL SYSTEM"
        );

        System.out.println(
                "   WEEK 9 - MODULE III"
        );

        System.out.println(
                "   INTERFACE, PACKAGES,"
        );

        System.out.println(
                "   EXCEPTIONS & VALIDATION"
        );

        System.out.println(
                "================================="
        );


        // ==============================
        // INTERFACE DEMONSTRATION
        // ==============================

        System.out.println(
                "\nINTERFACE DEMONSTRATION"
        );

        Validatable validator =
                new InputValidator(
                        "Shivani",
                        "9876543210",
                        "shivani@gmail.com"
                );

        System.out.println(
                "Input validation result: "
                        + validator.validate()
        );


        // ==============================
        // VALID CUSTOMER
        // ==============================

        System.out.println(
                "\nVALID CUSTOMER TEST"
        );

        try {

            validateCustomer(
                    "Shivani",
                    "9876543210",
                    "shivani@gmail.com"
            );

        } catch (InvalidCustomerException e) {

            System.out.println(
                    "Customer Error: "
                            + e.getMessage()
            );
        }


        // ==============================
        // INVALID CUSTOMER
        // ==============================

        System.out.println(
                "\nINVALID CUSTOMER TEST"
        );

        try {

            validateCustomer(
                    "Shivani",
                    "123",
                    "invalid-email"
            );

        } catch (InvalidCustomerException e) {

            System.out.println(
                    "Custom Exception Caught: "
                            + e.getMessage()
            );
        }


        // ==============================
        // PRODUCT
        // ==============================

        System.out.println(
                "\nPRODUCT VALIDATION TEST"
        );

        Product milk =
                new Product(
                        "P001",
                        "Milk",
                        50.0,
                        500.0,
                        20,
                        "8880003770108"
                );

        try {

            validateProduct(milk);

        } catch (InvalidProductException e) {

            System.out.println(
                    "Product Error: "
                            + e.getMessage()
            );
        }


        // ==============================
        // INVALID PRODUCT
        // ==============================

        System.out.println(
                "\nINVALID PRODUCT TEST"
        );

        Product invalidProduct =
                new Product(
                        "P004",
                        "",
                        -50.0,
                        500.0,
                        -1,
                        "0000000000000"
                );

        try {

            validateProduct(
                    invalidProduct
            );

        } catch (InvalidProductException e) {

            System.out.println(
                    "Custom Exception Caught: "
                            + e.getMessage()
            );
        }


        // ==============================
        // PURCHASE
        // ==============================

        System.out.println(
                "\nPURCHASE VALIDATION TEST"
        );

        Customer customer =
                new Customer(
                        1,
                        "Shivani",
                        "9876543210",
                        "shivani@gmail.com",
                        "Bangalore"
                );

        Purchase purchase =
                new Purchase(
                        1,
                        customer,
                        "UPI"
                );

        purchase.addProduct(milk);

        try {

            validatePurchase(
                    purchase
            );

        } catch (InvalidPurchaseException e) {

            System.out.println(
                    "Purchase Error: "
                            + e.getMessage()
            );
        }


        // ==============================
        // INVALID PURCHASE
        // ==============================

        System.out.println(
                "\nINVALID PURCHASE TEST"
        );

        Purchase invalidPurchase =
                new Purchase(
                        2,
                        customer,
                        ""
                );

        try {

            validatePurchase(
                    invalidPurchase
            );

        } catch (InvalidPurchaseException e) {

            System.out.println(
                    "Custom Exception Caught: "
                            + e.getMessage()
            );
        }


        // ==============================
        // COMPLETION
        // ==============================

        System.out.println(
                "\n================================="
        );

        System.out.println(
                "   WEEK 9 DEMO COMPLETED"
        );

        System.out.println(
                "================================="
        );
    }
}