public class Customer extends Vehicle {
    private String customerName;
    private String licenseNumber;
    private String contactNumber;
    public Customer(String customerName, String licenseNumber, String contactNumber, String vehicleType, String registrationNumber, double dailyRate, String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.customerName = customerName;
        this.licenseNumber = licenseNumber;
        this.contactNumber = contactNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public void setCustomerName(String customerName) {
        if(customerName.isEmpty()){
            System.out.println("Customer name cannot be empty.");
        } else{
        this.customerName = customerName;
        }}
    public void setLicenseNumber(String licenseNumber) {
        if(licenseNumber.isEmpty()){
            System.out.println("License number cannot be empty.");
        } else{
        this.licenseNumber = licenseNumber;
        }}
    public void setContactNumber(String contactNumber) {
        if(contactNumber.isEmpty() || contactNumber.length()<10){
            System.out.println("Contact number is invalid.");
        } else{
        this.contactNumber = contactNumber;
        }}

}
