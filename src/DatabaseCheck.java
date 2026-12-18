import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseCheck {

    public static void main(String[] args) {

        String url = "jdbc:sqlite:smartretail.db";

        System.out.println("=================================");
        System.out.println("   SMART RETAIL DATABASE CHECK");
        System.out.println("=================================");

        try (Connection connection =
                     DriverManager.getConnection(url);
             Statement statement =
                     connection.createStatement()) {

            System.out.println("Database connection: SUCCESS");
            System.out.println();

            String sql =
                    "SELECT id, name, price, weight, stock, barcode " +
                            "FROM products";

            ResultSet result =
                    statement.executeQuery(sql);

            boolean found = false;

            while (result.next()) {

                found = true;

                System.out.println(
                        "ID       : " + result.getString("id")
                );

                System.out.println(
                        "Name     : " + result.getString("name")
                );

                System.out.println(
                        "Price    : " + result.getDouble("price")
                );

                System.out.println(
                        "Weight   : " + result.getDouble("weight")
                );

                System.out.println(
                        "Stock    : " + result.getInt("stock")
                );

                System.out.println(
                        "Barcode  : " + result.getString("barcode")
                );

                System.out.println("---------------------------------");
            }

            if (!found) {
                System.out.println(
                        "NO PRODUCTS FOUND IN DATABASE."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "DATABASE ERROR: " + e.getMessage()
            );

            e.printStackTrace();
        }

        System.out.println("=================================");
        System.out.println("       DATABASE CHECK END");
        System.out.println("=================================");
    }
}