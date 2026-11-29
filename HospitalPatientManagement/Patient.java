package HospitalPatientManagement;


public class Patient extends Person {

    private int patientId;
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient(int patientId, String name, int age, String disease, String doctorName, double consultationFee) {

        super(name, age);

        this.patientId = patientId;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDisease() {
        return disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

