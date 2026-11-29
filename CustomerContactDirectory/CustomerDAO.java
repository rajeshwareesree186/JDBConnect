package CustomerContactDirectory;

import java.sql.*;
import java.util.*;

public class CustomerDAO {

    TreeMap<Integer, Customer> customers = new TreeMap<>();

    public void retrieveCustomers() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from customers";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            customers.clear();

            while (rs.next()) {
                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                customers.put(c.getCustomerId(), c);
            }

            con.close();
            System.out.println("Customers retrieved successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertCustomer(Customer c) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into customers values (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getPhoneNumber());
            ps.setString(4, c.getCity());

            ps.executeUpdate();

            customers.put(c.getCustomerId(), c);

            System.out.println("Customer inserted successfully");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayCustomers() {
        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            System.out.print("Key: " + entry.getKey() + " ");
            entry.getValue().display();
        }
    }

    public void searchCustomer(int id) {
        Customer c = customers.get(id);

        if (c != null) {
            c.display();
        } else {
            System.out.println("Customer not found");
        }
    }

    public void displayFirstCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("First Customer ID: " + customers.firstKey());
            customers.get(customers.firstKey()).display();
        }
    }

    public void displayLastCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("Last Customer ID: " + customers.lastKey());
            customers.get(customers.lastKey()).display();
        }
    }

    public void updatePhoneNumber(int id, String phone) {
        try {
            if (customers.containsKey(id)) {
                Connection con = DBConnection.getConnection();

                String sql = "update customers set phone_number = ? where customer_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, phone);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    customers.get(id).setPhoneNumber(phone);
                    System.out.println("Phone number updated successfully");
                } else {
                    System.out.println("Customer not found in database");
                }

                con.close();

            } else {
                System.out.println("Customer not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void totalCustomers() {
        System.out.println("Total customers: " + customers.size());
    }
}