public class Payment_8 extends Fine{
    private String paymentDate;
    private String paymentMode;
    public Payment_8(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn, String memberName, int memberId, String contactNumber, String borrowDate, String returnDate, double fineAmount, int daysLate, String paymentDate, String paymentMode) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, isbn, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate);
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }
    public String getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(String paymentDate) {
        if(paymentDate.isEmpty()){
            System.out.println("Please enter a payment date");
        }
        else{
        this.paymentDate = paymentDate;}
    }
    public String getPaymentMode() {
        return paymentMode;
    }
    public void setPaymentMode(String paymentMode) {
        if(paymentMode.isEmpty()){
            System.out.println("Please enter a payment mode");
        }
        else{
        this.paymentMode = paymentMode;}
    }
    

}
