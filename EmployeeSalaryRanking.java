
import java.sql.*;
import java.util.*;

public class EmployeeSalaryRanking {

    public static void main(String[] args) {

        TreeMap<Integer, Double> salaries = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company",
                "root",
                "sree"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from employees");

            while (rs.next()) {
                int id = rs.getInt("employee_id");
                double salary = rs.getDouble("salary");

                salaries.put(id, salary);
            }

            System.out.println("Employee Salaries:");

            for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            System.out.print("Enter employee ID to search: ");
            int searchId = sc.nextInt();

            if (salaries.containsKey(searchId)) {
                System.out.println("Salary: " + salaries.get(searchId));
            } else {
                System.out.println("Employee not found");
            }

            double highest = Collections.max(salaries.values());
            double lowest = Collections.min(salaries.values());

            System.out.println("Highest Salary: " + highest);
            System.out.println("Lowest Salary: " + lowest);

            double total = 0;

            for (double salary : salaries.values()) {
                total += salary;
            }

            double average = total / salaries.size();

            System.out.println("Average Salary: " + average);

            System.out.println("Employees earning above 50000:");

            rs = st.executeQuery(
                "select * from employees where salary > 50000"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getDouble("salary")
                );
            }

            System.out.print("Enter employee ID to update salary: ");
            int updateId = sc.nextInt();

            System.out.print("Enter new salary: ");
            double newSalary = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "update employees set salary=? where employee_id=?"
            );

            ps.setDouble(1, newSalary);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                salaries.put(updateId, newSalary);
                System.out.println("Salary updated successfully");
            } else {
                System.out.println("Employee not found");
            }

            System.out.println("Final Employee Salary Records:");

            for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

