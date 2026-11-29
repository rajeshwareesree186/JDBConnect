package StudentResultManagement;

public interface ResultOperations {
    void insertResult(StudentResult s);
    void retrieveResults(int studentId);
    void updateMarks(int resultId, int marks);
}