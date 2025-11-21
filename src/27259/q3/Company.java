public class Company extends Entity_3 {
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;
    public Company(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email) {
        super(id, createdDate, updatedDate);
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        if ( companyName.isEmpty()) {
            System.out.println("Company name cannot be empty.");
        }else{
        this.companyName = companyName;}
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if ( address.isEmpty()) {
            System.out.println("Address cannot be empty.");
        }else{
        this.address = address;}
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        if ( phoneNumber.isEmpty() || phoneNumber.length() < 10) {
            System.out.println("Phone number must be at least 10 digits.");
        }else{
        this.phoneNumber = phoneNumber;}
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if ( email.isEmpty() || !email.contains("@")) {
            System.out.println("Invalid email address.");
        }else{
        this.email = email;}
    }
    
    

}
