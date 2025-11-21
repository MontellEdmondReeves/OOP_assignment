public class RentalRecord extends Invoice {
    public RentalRecord(String paymentMode, int transactionId, double rentalCharge, double penaltyCharge, String rentalDate, String returnDate, int rentalDays, String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate, double totalCharge) {
        super(totalCharge, paymentMode, transactionId, rentalCharge, penaltyCharge, rentalDate, returnDate, rentalDays, customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
    }
    public double calculateTotalCharge() {
        return getRentalCharge() + getPenaltyCharge();
    }

}
