package EmployeeDepartmentManagement;

import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) {
        String sql = "insert into employees values (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());
            ps.setString(4, e.getClass().getSimpleName());
            ps.setInt(5, e.getDepartment().getDepartmentId());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully");

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void displayEmployeesByDepartment() {
        String sql = "select e.employee_id, e.employee_name, e.salary, e.role, d.department_name " +
                     "from employees e join departments d " +
                     "on e.department_id = d.department_id " +
                     "order by d.department_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("employee_name"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Role: " + rs.getString("role"));
                System.out.println("Department: " + rs.getString("department_name"));
                System.out.println("----------------------");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void searchEmployee(int id) {
        String sql = "select * from employees where employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Employee ID: " + rs.getInt("employee_id"));
                    System.out.println("Name: " + rs.getString("employee_name"));
                    System.out.println("Salary: " + rs.getDouble("salary"));
                    System.out.println("Role: " + rs.getString("role"));
                    System.out.println("Department ID: " + rs.getInt("department_id"));
                } else {
                    System.out.println("Employee not found");
                }
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void displayEmployeeDepartmentNames() {
        String sql = "select e.employee_name, d.department_name " +
                     "from employees e join departments d " +
                     "on e.department_id = d.department_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getString("employee_name") + " - " +
                    rs.getString("department_name")
                );
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}