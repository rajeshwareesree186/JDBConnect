package EmployeeDepartmentManagementHashmap;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO {

    HashMap<Integer, Employee> employees = new HashMap<>();

    public void insertEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into employees values (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            ps.executeUpdate();
            employees.put(e.getEmployeeId(), e);

            System.out.println("Employee inserted successfully");

            con.close();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }

    public void retrieveEmployees() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            employees.clear();

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.put(e.getEmployeeId(), e);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayEmployees() {
        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.print("Key: " + entry.getKey() + " ");
            entry.getValue().display();
        }
    }

    public void searchEmployee(int id) {
        Employee e = employees.get(id);

        if (e != null) {
            e.display();
        } else {
            System.out.println("Employee not found");
        }
    }

    public void checkEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists");
        } else {
            System.out.println("Employee ID does not exist");
        }
    }

    public void updateSalary(int id, double salary) {
        try {
            if (employees.containsKey(id)) {
                Connection con = DBConnection.getConnection();

                String sql = "update employees set salary = ? where employee_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setDouble(1, salary);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    employees.get(id).setSalary(salary);
                    System.out.println("Salary updated successfully");
                } else {
                    System.out.println("Employee not found in database");
                }

                con.close();
            } else {
                System.out.println("Employee not found in HashMap");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeEmployee(int id) {
        if (employees.containsKey(id)) {
            employees.remove(id);
            System.out.println("Employee removed from HashMap");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void displayByDepartment(String department) {
        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            Employee e = entry.getValue();

            if (e.getDepartment().equalsIgnoreCase(department)) {
                e.display();
            }
        }
    }
}
