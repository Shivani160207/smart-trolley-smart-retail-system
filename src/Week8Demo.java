public class Week8Demo {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   SMART RETAIL SYSTEM");
        System.out.println("   WEEK 8 - OOP DEMONSTRATION");
        System.out.println("=================================");

        // ==========================
        // USER
        // ==========================

        User user = new User(
                1,
                "demo_user",
                "demo_password",
                "ADMIN"
        );

        System.out.println("\nUSER");
        System.out.println(user);


        // ==========================
        // CUSTOMER
        // ==========================

        Customer customer = new Customer(
                1,
                "Demo Customer",
                "900000000",
                "demo@example.com",
                "Bengaluru"
        );

        System.out.println("\nCUSTOMER");
        System.out.println(customer);


        // ==========================
        // CATEGORY
        // ==========================

        Category category = new Category(
                1,
                "Food",
                "Food and grocery products"
        );

        System.out.println("\nCATEGORY");
        System.out.println(category);


        // ==========================
        // PRODUCTS
        // ==========================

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

        Product soap = new Product(
                "P003",
                "Soap",
                35.0,
                100.0,
                30,
                "123456789012345"
        );

        System.out.println("\nPRODUCTS");
        System.out.println(milk);
        System.out.println(bread);
        System.out.println(soap);


        // ==========================
        // PURCHASE
        // ==========================

        Purchase purchase =
                new Purchase(
                        1,
                        customer,
                        "UPI"
                );

        purchase.addProduct(milk);
        purchase.addProduct(bread);

        System.out.println("\nPURCHASE");
        System.out.println(purchase);

        System.out.println(
                "Purchase Total: Rs."
                        + purchase.getTotalAmount()
        );


        // ==========================
        // RECOMMENDATION
        // ==========================

        Recommendation recommendation =
                new Recommendation(
                        "Category Based"
                );

        Product[] products = {
                milk,
                bread,
                soap
        };

        System.out.println("\nRECOMMENDATION");
        System.out.println(
                recommendation
        );

        System.out.println(
                "Products considered for recommendation: "
                        + products.length
        );

        System.out.println("\n=================================");
        System.out.println("   WEEK 8 DEMO COMPLETED");
        System.out.println("=================================");
    }
}