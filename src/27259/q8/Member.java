public class Member extends Book {
    private String memberName;
    private int memberId;
    private String contactNumber;
    public Member(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn, String memberName, int memberId, String contactNumber) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn);
        this.memberName = memberName;
        this.memberId = memberId;
        this.contactNumber = contactNumber;
    }
    public String getMemberName() {
        return memberName;
    }
    public void setMemberName(String memberName) {
        if(memberName.isEmpty()){
            System.out.println("Please enter a member name");
        }
        else{
        this.memberName = memberName;}
    }
    public int getMemberId() {
        return memberId;
    }
    public void setMemberId(int memberId) {
        if(memberId<=0){
            System.out.println("Invalid Member ID");
        }
        else{
        this.memberId = memberId;}
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String contactNumber) {
        if(contactNumber.isEmpty() || contactNumber.length()!=10){
            System.out.println("Please enter a valid contact number");
        }
        else{
        this.contactNumber = contactNumber;}
    }
    

}
