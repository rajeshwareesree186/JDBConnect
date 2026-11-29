package Product Inventory management;


import java.sql.*;

public class ProductDAO implements ProductOperations {

    Connection con;

    public ProductDAO() {
        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root",
                "your_password"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CREATE
    public void addProduct(Product p) {
        try {
            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            ps.executeUpdate();
            System.out.println("Product added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public void viewProducts() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("productId") + " " +
                    rs.getString("productName") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("stockQuantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH
    public void searchProduct(int id) {
        try {
            String sql = "SELECT * FROM products WHERE productId=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Product Name: " +
                    rs.getString("productName"));
                System.out.println("Category: " +
                    rs.getString("category"));
                System.out.println("Price: " +
                    rs.getDouble("price"));
                System.out.println("Stock: " +
                    rs.getInt("stockQuantity"));
            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateProduct(Product p) {
        try {
            String sql = "UPDATE products SET productName=?, category=?, price=?, stockQuantity=? WHERE productId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product updated successfully!");
            else
                System.out.println("Product not found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteProduct(int id) {
        try {
            String sql = "DELETE FROM products WHERE productId=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product deleted successfully!");
            else
                System.out.println("Product not found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // LOW STOCK PRODUCTS
    public void displayLowStockProducts() {
        try {
            String sql = "SELECT * FROM products WHERE stockQuantity < 10";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("productId") + " " +
                    rs.getString("productName") + " " +
                    rs.getInt("stockQuantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
