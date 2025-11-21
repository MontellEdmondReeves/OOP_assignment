

public class Fine extends Borrow {
    private double fineAmount;
    private  int daysLate;
    public Fine(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn, String memberName, int memberId, String contactNumber, String borrowDate, String returnDate, double fineAmount, int daysLate) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn, memberName, memberId, contactNumber, borrowDate, returnDate);
        this.fineAmount = fineAmount;
        this.daysLate = daysLate;
    }
    public double getFineAmount() {
        return fineAmount;
    }
    public void setFineAmount(double fineAmount) {
        if(fineAmount<0){
            System.out.println("Fine amount cannot be negative");
        }
        else{
        this.fineAmount = fineAmount;}
    }
    public int getDaysLate() {
        return daysLate;
    }
    public void setDaysLate(int daysLate) {
        if(daysLate<0){
            System.out.println("Days late cannot be negative");
        }
        else{
        this.daysLate = daysLate;}
    }
    

}
