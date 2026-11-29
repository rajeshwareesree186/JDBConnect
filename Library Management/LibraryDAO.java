package Library Management;

import java.sql.*;

public class LibraryDAO {

    
    public void addBook(Book b) {
        String sql = "INSERT INTO books VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            ps.executeUpdate();
            System.out.println("Book added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    public void viewBooks() {
        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("bookId") + " | " +
                    rs.getString("bookName") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("availableCopies")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void registerMember(LibraryMember member) {
        String sql = "INSERT INTO members VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, member.getMemberType());

            ps.executeUpdate();

            // Polymorphism: calls the overridden method
            System.out.println("Member registered successfully!");
            System.out.println("Borrow limit: " +
                               member.calculateBorrowLimit());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void searchBook(int id) {
        String sql = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Book ID: " +
                                       rs.getInt("bookId"));
                    System.out.println("Book Name: " +
                                       rs.getString("bookName"));
                    System.out.println("Author: " +
                                       rs.getString("author"));
                    System.out.println("Available Copies: " +
                                       rs.getInt("availableCopies"));
                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void issueBook(int id) {
        String sql = "UPDATE books SET availableCopies = " +
                     "availableCopies - 1 " +
                     "WHERE bookId = ? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void returnBook(int id) {
        String sql = "UPDATE books SET availableCopies = " +
                     "availableCopies + 1 WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void displayAvailableBooks() {
        String sql = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nAvailable Books:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("bookId") + " | " +
                    rs.getString("bookName") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("availableCopies")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
