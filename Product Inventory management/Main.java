package Product Inventory management;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {

            System.out.println("\n--- PRODUCT INVENTORY MANAGEMENT ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Low Stock Products");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = sc.nextInt();

                    dao.addProduct(
                        new Product(id, name, category, price, stock)
                    );
                    break;

                case 2:
                    dao.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    dao.searchProduct(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Product Name: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String ucategory = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double uprice = sc.nextDouble();

                    System.out.print("Enter New Stock: ");
                    int ustock = sc.nextInt();

                    dao.updateProduct(
                        new Product(uid, uname, ucategory, uprice, ustock)
                    );
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    dao.deleteProduct(sc.nextInt());
                    break;

                case 6:
                    dao.displayLowStockProducts();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

