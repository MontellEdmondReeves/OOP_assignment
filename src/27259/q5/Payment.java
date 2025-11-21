public class Payment extends Charge {
    private String paymentMode;
    private int transactionId;
    public Payment(String paymentMode, int transactionId, double rentalCharge, double penaltyCharge, String rentalDate, String returnDate, int rentalDays, String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(rentalCharge, penaltyCharge, rentalDate, returnDate, rentalDays, customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.paymentMode = paymentMode;
        this.transactionId = transactionId;
    }
    public String getPaymentMode() {
        return paymentMode;
    }
    public int getTransactionId() {
        return transactionId;
    }
    public void setPaymentMode(String paymentMode) {
        if(paymentMode.isEmpty()){
            System.out.println("Payment mode cannot be empty.");
        } else{
        this.paymentMode = paymentMode;
        }}
    public void setTransactionId(int transactionId) {
        if(transactionId<=0){
            System.out.println("Transaction ID must be positive.");
        } else{
        this.transactionId = transactionId;
        }}
        

}
