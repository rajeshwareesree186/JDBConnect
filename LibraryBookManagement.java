
import java.sql.*;
import java.util.*;

class Book {
    int id;
    String name;
    String author;
    String category;
    int copies;

    Book(int id, String name, String author, String category, int copies) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.category = category;
        this.copies = copies;
    }

    void display() {
        System.out.println(id + " " + name + " " + author + " " + category + " " + copies);
    }
}

public class LibraryBookManagement {

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library",
                "root",
                "your_password"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from books");

            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("available_copies")
                );

                books.add(b);
                authors.add(b.author);
            }

            System.out.println("All Books:");

            for (Book b : books) {
                b.display();
            }

            System.out.println("Unique Authors:");

            for (String author : authors) {
                System.out.println(author);
            }

            System.out.print("Enter book ID to search: ");
            int searchId = sc.nextInt();

            boolean found = false;

            for (Book b : books) {
                if (b.id == searchId) {
                    b.display();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Book not found");
            }

            sc.nextLine();

            System.out.print("Enter category to search: ");
            String category = sc.nextLine();

            System.out.println("Books in " + category + " category:");

            for (Book b : books) {
                if (b.category.equalsIgnoreCase(category)) {
                    b.display();
                }
            }

            System.out.print("Enter book ID to update copies: ");
            int updateId = sc.nextInt();

            System.out.print("Enter new available copies: ");
            int newCopies = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "update books set available_copies=? where book_id=?"
            );

            ps.setInt(1, newCopies);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Book b : books) {
                    if (b.id == updateId) {
                        b.copies = newCopies;
                    }
                }

                System.out.println("Copies updated successfully");
            } else {
                System.out.println("Book not found");
            }

            System.out.print("Enter book ID to delete: ");
            int deleteId = sc.nextInt();

            ps = con.prepareStatement(
                "delete from books where book_id=?"
            );

            ps.setInt(1, deleteId);

            rows = ps.executeUpdate();

            if (rows > 0) {
                books.removeIf(b -> b.id == deleteId);
                System.out.println("Book deleted successfully");
            } else {
                System.out.println("Book not found");
            }

            authors.clear();

            for (Book b : books) {
                authors.add(b.author);
            }

            System.out.println("Final Book List:");

            for (Book b : books) {
                b.display();
            }

            System.out.println("Final Unique Authors:");

            for (String author : authors) {
                System.out.println(author);
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
