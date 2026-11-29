package OnlineShopping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDAO {

    public void insertCustomer(Customer c) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "insert into customers values (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getEmail());

        ps.executeUpdate();

        System.out.println("customer inserted");

        con.close();
    }

    public void insertProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "insert into products values (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();

        System.out.println("product inserted");

        con.close();
    }

    public void insertOrder(Order o) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "insert into orders values (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, o.getOrderId());
        ps.setInt(2, o.getCustomer().getCustomerId());
        ps.setInt(3, o.getProduct().getProductId());
        ps.setInt(4, o.getQuantity());
        ps.setDouble(5, o.getTotalAmount());

        ps.executeUpdate();

        System.out.println("order inserted");

        con.close();
    }

    public void displayOrders() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "select c.customer_name, p.product_name, o.quantity, o.total_amount " +
                     "from orders o " +
                     "join customers c on o.customer_id = c.customer_id " +
                     "join products p on o.product_id = p.product_id";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("customer name: " + rs.getString("customer_name"));
            System.out.println("product name: " + rs.getString("product_name"));
            System.out.println("quantity: " + rs.getInt("quantity"));
            System.out.println("total amount: " + rs.getDouble("total_amount"));
            System.out.println("---------------------------");
        }

        con.close();
    }
}
