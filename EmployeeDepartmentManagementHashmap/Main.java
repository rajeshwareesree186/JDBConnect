package EmployeeDepartmentManagementHashmap;

public class Main {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        dao.retrieveEmployees();

        System.out.println("\nAll Employees:");
        dao.displayEmployees();

        System.out.println("\nSearch Employee:");
        dao.searchEmployee(101);

        System.out.println("\nCheck Employee ID:");
        dao.checkEmployee(102);

        System.out.println("\nUpdate Salary:");
        dao.updateSalary(101, 60000);

        System.out.println("\nEmployees After Update:");
        dao.displayEmployees();

        System.out.println("\nEmployees in CSE Department:");
        dao.displayByDepartment("cse");

        System.out.println("\nRemove Employee:");
        dao.removeEmployee(103);

        System.out.println("\nFinal Employee List:");
        dao.displayEmployees();
    }
}
