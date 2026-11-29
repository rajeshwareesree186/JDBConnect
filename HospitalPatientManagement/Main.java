package HospitalPatientManagement;


public class Main {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        Patient p1 = new Patient(101, "siri", 20, "fever", "Dr. Ravi", 500);

        Patient p2 = new Patient(102, "ram", 25, "headache", "Dr. Kumar", 700);

        Patient p3 = new Patient(103, "john", 30, "diabetes", "Dr. Priya", 1000);

        Doctor d1 = new Doctor("Dr. Ravi", 45, "General Physician");

        System.out.println("Doctor Details");
        d1.displayDetails();

        System.out.println("\nRegistering Patients");

        dao.insertPatient(p1);
        dao.insertPatient(p2);
        dao.insertPatient(p3);

        System.out.println("\nAll Patients");

        dao.displayPatients();

        System.out.println("\nSearching Patient");

        dao.searchPatient(101);

        System.out.println("\nUpdating Doctor");

        dao.updateDoctor(101, "Dr. Kumar");

        System.out.println("\nUpdated Patient Details");

        dao.searchPatient(101);

        System.out.println("\nDeleting Patient");

        dao.deletePatient(103);

        System.out.println("\nRemaining Patients");

        dao.displayPatients();
    }
}

