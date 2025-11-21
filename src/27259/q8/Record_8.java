public class Record_8 extends Payment_8{
    private double totalFine;
    public Record_8(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn, String memberName, int memberId, String contactNumber, String borrowDate, String returnDate, double fineAmount, int daysLate, String paymentDate, String paymentMode, double totalFine) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
        this.totalFine = totalFine;
    }
    public double getTotalFine() {
        return totalFine;
    }
    public void setTotalFine(double totalFine) {
        if(totalFine<0){
            System.out.println("Total fine cannot be negative");
        }
        else{
        this.totalFine = totalFine;}
    }
    

}
