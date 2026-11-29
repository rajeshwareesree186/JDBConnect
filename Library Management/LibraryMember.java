package Library Management;

public abstract class LibraryMember {

    protected int memberId;
    protected String memberName;
    protected String memberType;

    public LibraryMember(int memberId, String memberName,
                         String memberType) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
    }

    public abstract int calculateBorrowLimit();

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMemberType() {
        return memberType;
    }
}
