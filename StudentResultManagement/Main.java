package StudentResultManagement;

public class Main {

    public static void main(String[] args) {

        ResultOperations operations = new ResultDAO();
        ResultDAO dao = (ResultDAO) operations;

        StudentResult s1 = new StudentResult(1, 101, "siri", "java", 90, "pass");
        StudentResult s2 = new StudentResult(2, 102, "ram", "sql", 75, "pass");
        StudentResult s3 = new StudentResult(3, 103, "john", "python", 35, "fail");
        StudentResult s4 = new StudentResult(4, 104, "anu", "java", 85, "pass");

        operations.insertResult(s1);
        operations.insertResult(s2);
        operations.insertResult(s3);
        operations.insertResult(s4);

        System.out.println("\nStudent results:");
        operations.retrieveResults(101);

        System.out.println("\nUpdating marks:");
        operations.updateMarks(3, 65);

        System.out.println("\nStudents scoring above 80:");
        dao.displayAbove80();

        System.out.println("\nAverage marks:");
        dao.averageMarks();

        System.out.println("\nHighest marks:");
        dao.highestMarks();

        System.out.println("\nDeleting result:");
        dao.deleteResult(4);
    }
}