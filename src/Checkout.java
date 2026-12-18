public class Checkout {

    // Check whether cart is empty
    public static boolean isCartEmpty(Cart cart) {

        return cart == null
                || cart.getItems().isEmpty();
    }


    // Get total amount
    public static double getTotal(Cart cart) {

        if (cart == null) {
            return 0.0;
        }

        return cart.calculateTotal();
    }


    // Generate E-Bill
    public static String createBill(
            Cart cart,
            String paymentMethod) {

        if (isCartEmpty(cart)) {

            return "CART IS EMPTY";
        }


        StringBuilder bill =
                new StringBuilder();


        // ==============================
        // BILL HEADER
        // ==============================

        bill.append(
                "====================================\n"
        );

        bill.append(
                "        SMART AUTONOMOUS\n"
        );

        bill.append(
                "             TROLLEY\n"
        );

        bill.append(
                "====================================\n\n"
        );


        bill.append(
                "              E-BILL\n"
        );

        bill.append(
                "------------------------------------\n"
        );


        // ==============================
        // PRODUCTS
        // ==============================

        for (CartItem item : cart.getItems()) {

            Product product =
                    item.getProduct();


            bill.append(
                    String.format(
                            "%-18s x%-3d ₹%.2f%n",
                            product.getName(),
                            item.getQuantity(),
                            item.getTotalPrice()
                    )
            );
        }


        // ==============================
        // TOTAL
        // ==============================

        bill.append(
                "------------------------------------\n"
        );

        bill.append(
                String.format(
                        "TOTAL:                  ₹%.2f%n",
                        cart.calculateTotal()
                )
        );

        bill.append(
                "------------------------------------\n"
        );


        // ==============================
        // PAYMENT DETAILS
        // ==============================

        bill.append(
                "Payment Method: "
                        + paymentMethod
                        + "\n"
        );

        bill.append(
                "Payment Status: PAID ✓\n"
        );


        // ==============================
        // FOOTER
        // ==============================

        bill.append("\n");

        bill.append(
                "       Thank you for shopping!\n"
        );

        bill.append(
                "       Visit us again!\n"
        );

        bill.append(
                "===================================="
        );


        return bill.toString();
    }
}