public class Borrow extends Member {
    private String borrowDate;
    private String returnDate;
    public Borrow(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn, String memberName, int memberId, String contactNumber, String borrowDate, String returnDate) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn, memberName, memberId, contactNumber);
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }
    public String getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(String borrowDate) {
        if(borrowDate.isEmpty()){
            System.out.println("Please enter a borrow date");
        }
        else{
        this.borrowDate = borrowDate;}
    }
    public String getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(String returnDate) {
        if(returnDate.isEmpty()){
            System.out.println("Please enter a return date");
        }
        else{
        this.returnDate = returnDate;}
    }

}
