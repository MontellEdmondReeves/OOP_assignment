public class School extends Entity_3 {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(String schoolName, String address, String phoneNumber, String email, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        if(schoolName.isEmpty()){
            System.out.println("School name cannot be empty");
        }else{
        this.schoolName = schoolName;}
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


