public class Vehicle extends Branch {
    private String vehicleType;
    private String registrationNumber;
    private double dailyRate;
    public Vehicle(String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
        this.dailyRate = dailyRate;
    }
    public String getVehicleType() {
        return vehicleType;
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public double getDailyRate() {
        return dailyRate;
    }
    public void setVehicleType(String vehicleType) {
        if(vehicleType.isEmpty()){
            System.out.println("Vehicle type cannot be empty.");
        } else{
        this.vehicleType = vehicleType;
        }}
    public void setRegistrationNumber(String registrationNumber) {
        if(registrationNumber.isEmpty()){
            System.out.println("Registration number cannot be empty.");
        } else{
        this.registrationNumber = registrationNumber;
        }}
    public void setDailyRate(double dailyRate) {
        if(dailyRate<=0){
            System.out.println("Daily rate must be positive.");
        } else{
        this.dailyRate = dailyRate;
        }}
        

}
