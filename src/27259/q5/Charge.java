public class Charge extends Rental {
    private double rentalCharge;
    private double penaltyCharge;
    public Charge(double rentalCharge, double penaltyCharge, String rentalDate, String returnDate, int rentalDays, String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(rentalDate, returnDate, rentalDays, customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.rentalCharge = rentalCharge;
        this.penaltyCharge = penaltyCharge;
    }
    public double getRentalCharge() {
        return rentalCharge;
    }
    public double getPenaltyCharge() {
        return penaltyCharge;
    }
    public void setRentalCharge(double rentalCharge) {
        if(rentalCharge<0){
            System.out.println("Rental charge cannot be negative.");
        } else{
        this.rentalCharge = rentalCharge;
        }}
    public void setPenaltyCharge(double penaltyCharge) {
        if(penaltyCharge<0){
            System.out.println("Penalty charge cannot be negative.");
        } else{
        this.penaltyCharge = penaltyCharge;
        }}
        

}
