package StudentNameManagement;

import java.sql.*;
import java.util.*;

public class StudentNameManagement {

    public static void main(String[] args) {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "sree"
            );

            String query = "select student_name from students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                names.add(rs.getString("student_name"));
            }

            Scanner sc = new Scanner(System.in);

            System.out.println("Student Names:");
            System.out.println(names);

            System.out.print("Enter name to search: ");
            String search = sc.nextLine();

            if (names.contains(search)) {
                System.out.println("Student found");
            } else {
                System.out.println("Student not found");
            }

            System.out.print("Enter new student name: ");
            String newName = sc.nextLine();

            if (names.add(newName)) {
                System.out.println("Student added");
            } else {
                System.out.println("Name already exists");
            }

            System.out.print("Enter name to remove: ");
            String removeName = sc.nextLine();

            if (names.remove(removeName)) {
                System.out.println("Student removed");
            } else {
                System.out.println("Student not found");
            }

            System.out.println("Final Student Names:");

            for (String name : names) {
                System.out.println(name);
            }

            System.out.println("Total unique students: " + names.size());

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
