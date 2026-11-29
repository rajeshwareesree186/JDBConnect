package EmployeeDepartmentManagement;

public class Main {

    public static void main(String[] args) {

        Department d1 = new Department(1, "development");
        Department d2 = new Department(2, "testing");
        Department d3 = new Department(3, "management");

        Employee e1 = new Developer(101, "siri", 50000, d1);
        Employee e2 = new Tester(102, "ram", 40000, d2);
        Employee e3 = new Manager(103, "john", 80000, d3);

        EmployeeDAO dao = new EmployeeDAO();

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        System.out.println("\nEmployees department-wise:");
        dao.displayEmployeesByDepartment();

        System.out.println("\nSearch employee:");
        dao.searchEmployee(101);

        System.out.println("\nEmployee names with department names:");
        dao.displayEmployeeDepartmentNames();

        System.out.println("\nEmployee bonuses:");

        Employee[] employees = {e1, e2, e3};

        for (Employee e : employees) {
            System.out.println("Name: " + e.getEmployeeName());
            System.out.println("Bonus: " + e.calculateBonus());
            System.out.println("----------------------");
        }
    }
}
