package HospitalPatientManagement;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void insertPatient(Patient p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into patients values (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();

            System.out.println("Patient registered successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayPatients() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from patients";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                );

                p.displayDetails();

                System.out.println("----------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchPatient(int patientId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from patients where patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                );

                p.displayDetails();

            } else {
                System.out.println("Patient not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateDoctor(int patientId, String doctorName) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "update patients set doctorName = ? where patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, doctorName);
            ps.setInt(2, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor assigned successfully");
            } else {
                System.out.println("Patient not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deletePatient(int patientId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "delete from patients where patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully");
            } else {
                System.out.println("Patient not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

