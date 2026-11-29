package Library Management;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Register Student");
            System.out.println("4. Register Faculty");
            System.out.println("5. Search Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Available Books");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    Book b = new Book(id, name, author, copies);
                    dao.addBook(b);
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();

                    LibraryMember student =
                        new StudentMember(sid, sname);

                    dao.registerMember(student);
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int fid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String fname = sc.nextLine();

                    LibraryMember faculty =
                        new FacultyMember(fid, fname);

                    dao.registerMember(faculty);
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    dao.searchBook(searchId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();

                    dao.issueBook(issueId);
                    break;

                case 7:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();

                    dao.returnBook(returnId);
                    break;

                case 8:
                    dao.displayAvailableBooks();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
