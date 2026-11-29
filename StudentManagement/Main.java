package StudentManagement;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(101, "siri", "cse", 20, 90);
        Student s2 = new Student(102, "ram", "ece", 21, 80);
        Student s3 = new Student(103, "john", "cse", 20, 75);

        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        dao.retrieveStudents();

        System.out.println("\nAll Students:");
        dao.displayStudents();

        System.out.println("\nSearch Student:");
        dao.searchStudent(101);

        System.out.println("\nCSE Students:");
        dao.displayByDepartment("cse");

        System.out.println("\nUpdate Marks:");
        dao.updateMarks(101, 95);

        System.out.println("\nDelete Student:");
        dao.deleteStudent(103);

        System.out.println("\nFinal Student List:");
        dao.displayStudents();

        dao.totalStudents();
    }
}