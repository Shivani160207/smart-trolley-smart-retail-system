import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PurchaseHistory {

    // =====================================================
    // RECORD COMPLETED PURCHASE
    // =====================================================

    public static int recordPurchase(
            Cart cart,
            String paymentMethod) {

        if (cart == null || cart.isEmpty()) {
            return -1;
        }

        String purchaseSql =
                "INSERT INTO purchases " +
                        "(total_amount, payment_method) " +
                        "VALUES (?, ?)";

        String itemSql =
                "INSERT INTO purchase_items " +
                        "(purchase_id, product_id, product_name, " +
                        "quantity, price) " +
                        "VALUES (?, ?, ?, ?, ?)";

        Connection connection = null;

        try {

            connection = Database.getConnection();

            // Start transaction
            connection.setAutoCommit(false);

            int purchaseId;

            // ---------------------------------------------
            // Save purchase information
            // ---------------------------------------------

            try (
                    PreparedStatement ps =
                            connection.prepareStatement(
                                    purchaseSql,
                                    PreparedStatement.RETURN_GENERATED_KEYS
                            )
            ) {

                ps.setDouble(
                        1,
                        cart.calculateTotal()
                );

                ps.setString(
                        2,
                        paymentMethod
                );

                ps.executeUpdate();

                try (
                        ResultSet keys =
                                ps.getGeneratedKeys()
                ) {

                    if (!keys.next()) {

                        connection.rollback();

                        return -1;
                    }

                    purchaseId =
                            keys.getInt(1);
                }
            }

            // ---------------------------------------------
            // Save individual purchased items
            // ---------------------------------------------

            try (
                    PreparedStatement ps =
                            connection.prepareStatement(
                                    itemSql
                            )
            ) {

                for (CartItem item :
                        cart.getItems()) {

                    Product product =
                            item.getProduct();

                    ps.setInt(
                            1,
                            purchaseId
                    );

                    ps.setString(
                            2,
                            product.getId()
                    );

                    ps.setString(
                            3,
                            product.getName()
                    );

                    ps.setInt(
                            4,
                            item.getQuantity()
                    );

                    ps.setDouble(
                            5,
                            product.getPrice()
                    );

                    ps.addBatch();
                }

                ps.executeBatch();
            }

            // Complete transaction
            connection.commit();

            System.out.println(
                    "Purchase recorded successfully."
            );

            System.out.println(
                    "Purchase ID: "
                            + purchaseId
            );

            return purchaseId;

        } catch (SQLException e) {

            System.out.println(
                    "Purchase history error: "
                            + e.getMessage()
            );

            try {

                if (connection != null) {
                    connection.rollback();
                }

            } catch (SQLException rollbackError) {

                System.out.println(
                        "Rollback error: "
                                + rollbackError.getMessage()
                );
            }

            return -1;

        } finally {

            try {

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {

                System.out.println(
                        "Connection close error: "
                                + e.getMessage()
                );
            }
        }
    }


    // =====================================================
    // DISPLAY ALL PURCHASE HISTORY
    // =====================================================

    public static void showHistory() {

        String sql =
                "SELECT id, purchase_date, " +
                        "total_amount, payment_method " +
                        "FROM purchases " +
                        "ORDER BY purchase_date DESC";

        try (
                Connection connection =
                        Database.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            System.out.println();
            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "           PURCHASE HISTORY"
            );

            System.out.println(
                    "=========================================="
            );

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "Purchase ID : "
                                + rs.getInt("id")
                );

                System.out.println(
                        "Date        : "
                                + rs.getString(
                                "purchase_date"
                        )
                );

                System.out.println(
                        "Total       : Rs."
                                + String.format(
                                "%.2f",
                                rs.getDouble(
                                        "total_amount"
                                )
                        )
                );

                System.out.println(
                        "Payment     : "
                                + rs.getString(
                                "payment_method"
                        )
                );

                System.out.println(
                        "------------------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No purchases found."
                );
            }

            System.out.println(
                    "=========================================="
            );

        } catch (SQLException e) {

            System.out.println(
                    "Unable to retrieve purchase history: "
                            + e.getMessage()
            );
        }
    }
}