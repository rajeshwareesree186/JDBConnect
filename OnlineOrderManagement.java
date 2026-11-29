
import java.sql.*;
import java.util.*;

class Order {
    int id;
    String customer;
    String product;
    double amount;
    String status;

    Order(int id, String customer, String product, double amount, String status) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.amount = amount;
        this.status = status;
    }

    void display() {
        System.out.println(id + " " + customer + " " + product + " " + amount + " " + status);
    }
}

public class OnlineOrderManagement {

    public static void main(String[] args) {

        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        LinkedList<Order> pendingOrders = new LinkedList<>();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "your_password"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from orders");

            while (rs.next()) {
                Order o = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(o.id, o);

                if (o.status.equalsIgnoreCase("pending")) {
                    pendingOrders.add(o);
                }
            }

            System.out.println("All Orders:");

            for (Order o : orders.values()) {
                o.display();
            }

            System.out.println("\nPending Orders:");

            for (Order o : pendingOrders) {
                o.display();
            }

            if (!pendingOrders.isEmpty()) {

                Order firstOrder = pendingOrders.getFirst();

                PreparedStatement ps = con.prepareStatement(
                    "update orders set order_status=? where order_id=?"
                );

                ps.setString(1, "completed");
                ps.setInt(2, firstOrder.id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    firstOrder.status = "completed";
                    pendingOrders.removeFirst();

                    System.out.println("\nOrder processed successfully");
                    firstOrder.display();
                }

            } else {
                System.out.println("\nNo pending orders available");
            }

            System.out.println("\nRemaining Pending Orders:");

            for (Order o : pendingOrders) {
                o.display();
            }

            System.out.println("\nFinal All Orders:");

            for (Order o : orders.values()) {
                o.display();
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
