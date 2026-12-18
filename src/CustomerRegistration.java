import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerRegistration {

    public static boolean registerCustomer(
            Customer customer) {

        if (customer == null) {
            return false;
        }

        if (customer.getName() == null ||
                customer.getName().trim().isEmpty()) {

            return false;
        }

        if (customer.getPhone() == null ||
                customer.getPhone().trim().isEmpty()) {

            return false;
        }

        if (customer.getEmail() == null ||
                customer.getEmail().trim().isEmpty()) {

            return false;
        }

        String checkSql =
                "SELECT id FROM customers WHERE phone = ?";

        String insertSql =
                "INSERT INTO customers " +
                        "(name, phone, email, address) " +
                        "VALUES (?, ?, ?, ?)";

        try (
                Connection connection =
                        Database.getConnection();
                PreparedStatement check =
                        connection.prepareStatement(checkSql)
        ) {

            check.setString(
                    1,
                    customer.getPhone()
            );

            try (ResultSet rs =
                         check.executeQuery()) {

                if (rs.next()) {

                    System.out.println(
                            "Customer already registered."
                    );

                    return false;
                }
            }

            try (
                    PreparedStatement ps =
                            connection.prepareStatement(
                                    insertSql
                            )
            ) {

                ps.setString(
                        1,
                        customer.getName()
                );

                ps.setString(
                        2,
                        customer.getPhone()
                );

                ps.setString(
                        3,
                        customer.getEmail()
                );

                ps.setString(
                        4,
                        customer.getAddress()
                );

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Customer registration error: "
                            + e.getMessage()
            );

            return false;
        }
    }
}