import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Creates the products table and inserts sample records.
 * Run once, then start TrolleyServer normally.
 *
 * Uses the existing Database.getConnection(), so it targets the same
 * smartretail.db path as the current application.
 */
public class DatabaseInitializer {

    private static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS products (" +
                    "id TEXT PRIMARY KEY, " +
                    "name TEXT NOT NULL, " +
                    "price REAL NOT NULL CHECK(price >= 0), " +
                    "weight REAL NOT NULL CHECK(weight >= 0), " +
                    "stock INTEGER NOT NULL DEFAULT 0 CHECK(stock >= 0), " +
                    "barcode TEXT UNIQUE)";

    private static final String[][] PRODUCTS = {
            {"P001","Milk 500 ml","30.00","520.0","25","8901000000011"},
            {"P002","Milk 500 ml Premium","35.00","520.0","20","8901000000012"},
            {"P003","Curd 400 g","40.00","420.0","18","8901000000013"},
            {"P004","Paneer 200 g","90.00","220.0","12","8901000000014"},
            {"P005","Butter 100 g","58.00","120.0","15","8901000000015"},
            {"P006","Cheese Slices 200 g","125.00","230.0","10","8901000000016"},
            {"P007","Basmati Rice 1 kg","120.00","1020.0","20","8901000000017"},
            {"P008","Wheat Atta 1 kg","55.00","1020.0","24","8901000000018"},
            {"P009","Toor Dal 500 g","85.00","520.0","16","8901000000019"},
            {"P010","Sugar 1 kg","48.00","1020.0","22","8901000000020"},
            {"P011","Iodized Salt 1 kg","25.00","1020.0","30","8901000000021"},
            {"P012","Sunflower Oil 1 L","145.00","930.0","14","8901000000022"},
            {"P013","Poha 500 g","42.00","520.0","17","8901000000023"},
            {"P014","Rava 500 g","35.00","520.0","16","8901000000024"},
            {"P015","Instant Noodles Pack","15.00","80.0","40","8901000000025"},
            {"P016","Cream Biscuits 120 g","20.00","130.0","35","8901000000026"},
            {"P017","Potato Chips 50 g","20.00","60.0","28","8901000000027"},
            {"P018","Milk Chocolate 40 g","40.00","45.0","20","8901000000028"},
            {"P019","Salted Peanuts 100 g","35.00","110.0","14","8901000000029"},
            {"P020","Popcorn 60 g","25.00","70.0","18","8901000000030"},
            {"P021","Bottled Water 1 L","20.00","1030.0","50","8901000000031"},
            {"P022","Orange Juice 1 L","110.00","1050.0","12","8901000000032"},
            {"P023","Cola 750 ml","40.00","800.0","25","8901000000033"},
            {"P024","Tea 250 g","135.00","270.0","11","8901000000034"},
            {"P025","Instant Coffee 100 g","160.00","120.0","9","8901000000035"},
            {"P026","Bath Soap 100 g","35.00","110.0","30","8901000000036"},
            {"P027","Shampoo 180 ml","125.00","210.0","12","8901000000037"},
            {"P028","Toothpaste 150 g","95.00","170.0","16","8901000000038"},
            {"P029","Laundry Detergent 1 kg","115.00","1030.0","13","8901000000039"},
            {"P030","Dishwash Liquid 500 ml","95.00","550.0","15","8901000000040"}
    };

    public static void main(String[] args) {
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try (Statement statement = connection.createStatement()) {
                statement.execute(CREATE_TABLE);
            }

            String insert =
                    "INSERT OR IGNORE INTO products " +
                            "(id, name, price, weight, stock, barcode) VALUES (?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps = connection.prepareStatement(insert)) {
                for (String[] p : PRODUCTS) {
                    ps.setString(1, p[0]);
                    ps.setString(2, p[1]);
                    ps.setDouble(3, Double.parseDouble(p[2]));
                    ps.setDouble(4, Double.parseDouble(p[3]));
                    ps.setInt(5, Integer.parseInt(p[4]));
                    ps.setString(6, p[5]);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            connection.commit();

            try (Statement statement = connection.createStatement();
                 ResultSet rs = statement.executeQuery("SELECT COUNT(*) FROM products")) {
                if (rs.next()) {
                    System.out.println("SQLite initialized. Product rows in database: " + rs.getInt(1));
                }
            }
            System.out.println("Database file path is relative to the Java working directory: smartretail.db");
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
