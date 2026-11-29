package CustomerContactDirectory;

public class Main {
    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        dao.retrieveCustomers();

        System.out.println("\nAll Customers:");
        dao.displayCustomers();

        System.out.println("\nSearch Customer:");
        dao.searchCustomer(103);

        System.out.println("\nFirst Customer:");
        dao.displayFirstCustomer();

        System.out.println("\nLast Customer:");
        dao.displayLastCustomer();

        System.out.println("\nUpdate Phone Number:");
        dao.updatePhoneNumber(101, "9999999999");

        System.out.println("\nCustomers After Update:");
        dao.displayCustomers();

        System.out.println("\nTotal Customers:");
        dao.totalCustomers();
    }
}