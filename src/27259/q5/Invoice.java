public class Invoice extends Payment {
    private double totalCharge;
    public Invoice(double totalCharge, String paymentMode, int transactionId, double rentalCharge, double penaltyCharge, String rentalDate, String returnDate, int rentalDays, String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(paymentMode, transactionId, rentalCharge, penaltyCharge, rentalDate, returnDate, rentalDays, customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.totalCharge = totalCharge;
    }
    public double getTotalCharge() {
        return totalCharge;
    }
    public void setTotalCharge(double totalCharge) {
        if(totalCharge<0){
            System.out.println("Total charge cannot be negative.");
        } else{
        this.totalCharge = totalCharge;
        }}
        

}
