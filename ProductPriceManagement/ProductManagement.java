package ProductPriceManagement;


import java.sql.*;
import java.util.*;

class ProductManagement {
    int id;
    String name;
    double price;
    int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    void display() {
        System.out.println(id + " " + name + " " + price + " " + stock);
    }
}

public class ProductManagement {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();
        HashMap<Integer, Double> priceMap = new HashMap<>();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "your_password"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from products");

            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock_quantity");

                Product p = new Product(id, name, price, stock);

                products.add(p);
                priceMap.put(id, price);
            }

            System.out.println("All Products:");

            for (Product p : products) {
                p.display();
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter product ID to search price: ");
            int searchId = sc.nextInt();

            if (priceMap.containsKey(searchId)) {
                System.out.println("Product Price: " + priceMap.get(searchId));
            } else {
                System.out.println("Product not found");
            }

            System.out.println("Products costing more than 5000:");

            for (Product p : products) {
                if (p.price > 5000) {
                    p.display();
                }
            }

            System.out.print("Enter product ID to update price: ");
            int updateId = sc.nextInt();

            System.out.print("Enter new price: ");
            double newPrice = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "update products set price=? where product_id=?"
            );

            ps.setDouble(1, newPrice);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Product p : products) {
                    if (p.id == updateId) {
                        p.price = newPrice;
                    }
                }

                priceMap.put(updateId, newPrice);

                System.out.println("Price updated successfully");

            } else {
                System.out.println("Product not found");
            }

            System.out.println("Final Product List:");

            for (Product p : products) {
                p.display();
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

