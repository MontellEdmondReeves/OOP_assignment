public class Hospital extends Entity_3 {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hospital(String address, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.address = address;
        this.email = email;
        this.hospitalName = hospitalName;
        this.phoneNumber = phoneNumber;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        if(hospitalName.isEmpty()){
            System.out.println("Hospital name cannot be empty");
        }else{
        this.hospitalName = hospitalName;}
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if(address.isEmpty()){
            System.out.println("Address cannot be empty");}
        else{
        this.address = address;}
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.isEmpty() || phoneNumber.length()<10){
            System.out.println("Invalid phone number");
        }
        else{
        this.phoneNumber = phoneNumber;}
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email.isEmpty() || !email.contains("@")){
            System.out.println("Invalid email");
        }
        else{
        this.email = email;}
    }
    

}
