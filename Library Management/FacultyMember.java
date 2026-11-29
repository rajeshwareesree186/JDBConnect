package Library Management;

public class FacultyMember extends LibraryMember {

    public FacultyMember(int id, String name) {
        super(id, name, "Faculty");
    }

    @Override
    public int calculateBorrowLimit() {
        return 5;
    }
}
