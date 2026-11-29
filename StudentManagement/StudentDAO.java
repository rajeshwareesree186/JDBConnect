package StudentManagement;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    ArrayList<Student> list = new ArrayList<>();

    public void insertStudent(Student s) {
        String sql = "insert into students values (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            ps.executeUpdate();
            System.out.println("Student inserted");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Student> retrieveStudents() {
        list.clear();

        String sql = "select * from students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                list.add(s);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    public void displayStudents() {
        for (Student s : list) {
            s.display();
        }
    }

    public void searchStudent(int id) {
        for (Student s : list) {
            if (s.getStudentId() == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found");
    }

    public void displayByDepartment(String department) {
        for (Student s : list) {
            if (s.getDepartment().equalsIgnoreCase(department)) {
                s.display();
            }
        }
    }

    public void updateMarks(int id, double marks) {
        String sql = "update students set marks = ? where student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Student s : list) {
                    if (s.getStudentId() == id) {
                        s.setMarks(marks);
                        break;
                    }
                }

                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String sql = "delete from students where student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                list.removeIf(s -> s.getStudentId() == id);
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void totalStudents() {
        System.out.println("Total students: " + list.size());
    }
}