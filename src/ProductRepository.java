import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    // =====================================================
    // FIND PRODUCT BY ID
    // =====================================================

    public Product findProductById(String id) {

        String sql =
                "SELECT id, name, price, weight, stock, barcode " +
                        "FROM products WHERE id = ?";

        try (
                Connection connection = Database.getConnection();
                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return fromResultSet(rs);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Find product by ID error: "
                            + e.getMessage()
            );
        }

        return null;
    }


    // =====================================================
    // FIND PRODUCT BY BARCODE
    // =====================================================

    public Product findProductByBarcode(String barcode) {

        String sql =
                "SELECT id, name, price, weight, stock, barcode " +
                        "FROM products WHERE barcode = ?";

        try (
                Connection connection = Database.getConnection();
                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(1, barcode);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return fromResultSet(rs);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Find product by barcode error: "
                            + e.getMessage()
            );
        }

        return null;
    }


    // =====================================================
    // FIND PRODUCT BY ID OR BARCODE
    // =====================================================

    public Product findProduct(String input) {

        Product product =
                findProductById(input);

        if (product != null) {
            return product;
        }

        return findProductByBarcode(input);
    }


    // =====================================================
    // GET ALL PRODUCTS
    // =====================================================

    public List<Product> getAllProducts() {

        List<Product> products =
                new ArrayList<>();

        String sql =
                "SELECT id, name, price, weight, stock, barcode " +
                        "FROM products";

        try (
                Connection connection = Database.getConnection();
                PreparedStatement ps =
                        connection.prepareStatement(sql);
                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                products.add(
                        fromResultSet(rs)
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Get products error: "
                            + e.getMessage()
            );
        }

        return products;
    }


    // =====================================================
    // UPDATE STOCK
    // =====================================================

    public boolean updateStock(
            String id,
            int newStock
    ) {

        String sql =
                "UPDATE products SET stock = ? " +
                        "WHERE id = ?";

        try (
                Connection connection = Database.getConnection();
                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setInt(1, newStock);
            ps.setString(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Update stock error: "
                            + e.getMessage()
            );

            return false;
        }
    }


    // =====================================================
    // CONVERT DATABASE ROW TO PRODUCT
    // =====================================================

    private Product fromResultSet(
            ResultSet rs
    ) throws SQLException {

        return new Product(
                rs.getString("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getDouble("weight"),
                rs.getInt("stock"),
                rs.getString("barcode")
        );
    }
    public boolean registerProduct(Product product) {

        if (product == null) {
            return false;
        }

        if (product.getId() == null ||
                product.getId().trim().isEmpty()) {

            return false;
        }

        if (product.getName() == null ||
                product.getName().trim().isEmpty()) {

            return false;
        }

        if (product.getPrice() < 0 ||
                product.getWeight() < 0 ||
                product.getStock() < 0) {

            return false;
        }

        String sql =
                "INSERT INTO products " +
                        "(id, name, price, weight, stock, barcode) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection connection =
                        Database.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    product.getId()
            );

            ps.setString(
                    2,
                    product.getName()
            );

            ps.setDouble(
                    3,
                    product.getPrice()
            );

            ps.setDouble(
                    4,
                    product.getWeight()
            );

            ps.setInt(
                    5,
                    product.getStock()
            );

            ps.setString(
                    6,
                    product.getBarcode()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Product registration error: "
                            + e.getMessage()
            );

            return false;
        }
    }
}