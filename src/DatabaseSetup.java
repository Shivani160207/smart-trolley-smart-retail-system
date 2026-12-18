import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    private DatabaseSetup() {
    }

    public static void initialize() {

        // =====================================================
        // PRODUCTS TABLE
        // =====================================================

        String createProductsTable =
                "CREATE TABLE IF NOT EXISTS products (" +
                        "id TEXT PRIMARY KEY, " +
                        "name TEXT NOT NULL, " +
                        "price REAL NOT NULL, " +
                        "weight REAL NOT NULL, " +
                        "stock INTEGER NOT NULL, " +
                        "barcode TEXT UNIQUE NOT NULL" +
                        ")";


        // =====================================================
        // PURCHASES TABLE
        // =====================================================

        String createPurchasesTable =
                "CREATE TABLE IF NOT EXISTS purchases (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "purchase_date DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                        "total_amount REAL NOT NULL, " +
                        "payment_method TEXT NOT NULL" +
                        ")";


        // =====================================================
        // PURCHASE ITEMS TABLE
        // =====================================================

        String createPurchaseItemsTable =
                "CREATE TABLE IF NOT EXISTS purchase_items (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "purchase_id INTEGER NOT NULL, " +
                        "product_id TEXT NOT NULL, " +
                        "product_name TEXT NOT NULL, " +
                        "quantity INTEGER NOT NULL, " +
                        "price REAL NOT NULL, " +
                        "FOREIGN KEY(purchase_id) " +
                        "REFERENCES purchases(id)" +
                        ")";


        try (
                Connection connection =
                        Database.getConnection();

                Statement statement =
                        connection.createStatement()
        ) {

            // Create tables
            statement.executeUpdate(
                    createProductsTable
            );

            statement.executeUpdate(
                    createPurchasesTable
            );

            statement.executeUpdate(
                    createPurchaseItemsTable
            );


            // =================================================
            // DEFAULT PRODUCTS
            // =================================================

            addProductIfMissing(
                    connection,
                    "P001",
                    "Milk",
                    50.0,
                    500.0,
                    20,
                    "8880003770108"
            );

            addProductIfMissing(
                    connection,
                    "P002",
                    "Bread",
                    40.0,
                    400.0,
                    15,
                    "923123424327"
            );

            addProductIfMissing(
                    connection,
                    "P003",
                    "Soap",
                    35.0,
                    100.0,
                    30,
                    "123456789012345"
            );


            System.out.println(
                    "Database initialized successfully."
            );

        } catch (SQLException e) {

            System.out.println(
                    "Database setup error: "
                            + e.getMessage()
            );
        }
    }


    // =====================================================
    // ADD PRODUCT IF IT DOES NOT EXIST
    // =====================================================

    private static void addProductIfMissing(
            Connection connection,
            String id,
            String name,
            double price,
            double weight,
            int stock,
            String barcode)
            throws SQLException {

        String sql =
                "INSERT OR IGNORE INTO products " +
                        "(id, name, price, weight, stock, barcode) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    id
            );

            ps.setString(
                    2,
                    name
            );

            ps.setDouble(
                    3,
                    price
            );

            ps.setDouble(
                    4,
                    weight
            );

            ps.setInt(
                    5,
                    stock
            );

            ps.setString(
                    6,
                    barcode
            );

            ps.executeUpdate();
        }
    }


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        initialize();
    }
}