package OnlineShopping;

public class Main {
    public static void main(String[] args) throws Exception {

        OrderDAO dao = new OrderDAO();

        Customer c1 = new Customer(1, "siri", "siri@gmail.com");
        Customer c2 = new Customer(2, "ram", "ram@gmail.com");

        Product p1 = new Product(101, "laptop", 50000);
        Product p2 = new Product(102, "mobile", 20000);

        dao.insertCustomer(c1);
        dao.insertCustomer(c2);

        dao.insertProduct(p1);
        dao.insertProduct(p2);

        Order o1 = new Order(1001, c1, p1, 2);
        Order o2 = new Order(1002, c2, p2, 1);

        dao.insertOrder(o1);
        dao.insertOrder(o2);

        System.out.println("\norder details");

        dao.displayOrders();
    }
}