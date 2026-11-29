package UniqueProductHashSet;

import java.sql.*;
import java.util.*;

public class ProductDAO {

    HashSet<String> categories = new HashSet<>();
    ArrayList<Product> products = new ArrayList<>();

    public void retrieveProducts() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from products";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            products.clear();
            categories.clear();

            while (rs.next()) {
                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price")
                );

                products.add(p);
                categories.add(p.getCategory());
            }

            con.close();
            System.out.println("Products retrieved successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayProducts() {
        for (Product p : products) {
            System.out.println(
                p.getProductId() + " " +
                p.getProductName() + " " +
                p.getCategory() + " " +
                p.getPrice()
            );
        }
    }

    public void displayCategories() {
        for (String category : categories) {
            System.out.println(category);
        }
    }

    public void searchCategory(String category) {
        if (categories.contains(category)) {
            System.out.println("Category exists");
        } else {
            System.out.println("Category does not exist");
        }
    }

    public void addCategory(String category) {
        categories.add(category);
        System.out.println("Category added successfully");
    }

    public void removeCategory(String category) {
        if (categories.remove(category)) {
            System.out.println("Category removed successfully");
        } else {
            System.out.println("Category not found");
        }
    }

    public void totalCategories() {
        System.out.println("Total unique categories: " + categories.size());
    }

    public void insertProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into products values (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());

            ps.executeUpdate();

            products.add(p);
            categories.add(p.getCategory());

            System.out.println("Product inserted successfully");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}