package StudentResultManagement;

import java.sql.*;

public class ResultDAO implements ResultOperations {

    public void insertResult(StudentResult s) {
        String sql = "insert into exam_results values (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            ps.executeUpdate();
            System.out.println("Result inserted successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void retrieveResults(int studentId) {
        String sql = "select * from exam_results where studentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println("Result ID: " + rs.getInt("resultId"));
                    System.out.println("Student ID: " + rs.getInt("studentId"));
                    System.out.println("Name: " + rs.getString("studentName"));
                    System.out.println("Subject: " + rs.getString("subject"));
                    System.out.println("Marks: " + rs.getInt("marks"));
                    System.out.println("Result: " + rs.getString("result"));
                    System.out.println("---------------------");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateMarks(int resultId, int marks) {
        String sql = "update exam_results set marks = ?, result = ? where resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, marks);
            ps.setString(2, marks >= 40 ? "pass" : "fail");
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Result not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayAbove80() {
        String sql = "select * from exam_results where marks > 80";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getString("studentName") + " - " +
                    rs.getString("subject") + " - " +
                    rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void averageMarks() {
        String sql = "select avg(marks) as average from exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("Average marks: " + rs.getDouble("average"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void highestMarks() {
        String sql = "select max(marks) as highest from exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("Highest marks: " + rs.getInt("highest"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteResult(int resultId) {
        String sql = "delete from exam_results where resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Result deleted successfully");
            } else {
                System.out.println("Result not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}