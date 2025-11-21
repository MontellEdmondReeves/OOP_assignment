public class Rental extends Customer {
    private String rentalDate;
    private String returnDate;
    private int rentalDays;
    public Rental(String rentalDate, String returnDate, int rentalDays, String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.rentalDays = rentalDays;
    }
    public String getRentalDate() {
        return rentalDate;
    }
    public String getReturnDate() {
        return returnDate;
    }
    public int getRentalDays() {
        return rentalDays;
    }
    public void setRentalDate(String rentalDate) {
        if(rentalDate.isEmpty()){
            System.out.println("Rental date cannot be empty.");
        } else{
        this.rentalDate = rentalDate;
        }}
    public void setReturnDate(String returnDate) {
        if(returnDate.isEmpty()){
            System.out.println("Return date cannot be empty.");
        } else{
        this.returnDate = returnDate;
        }}
    public void setRentalDays(int rentalDays) {
        if(rentalDays<=0){
            System.out.println("Rental days must be positive.");
        } else{
        this.rentalDays = rentalDays;
        }}
        

}
