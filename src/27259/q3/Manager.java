public class Manager extends Department_3 {
    private String managerName;
    private String managerEmail;
    private String phone;

    public Manager(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String managerName, String managerEmail, String phone) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);
        this.managerName = managerName;
        this.managerEmail = managerEmail;
        this.phone = phone;
    }

    public String getManagerName() {
        return managerName;
    }
    public void setManagerName(String managerName) {
        if ( managerName.isEmpty()) {
            System.out.println("Manager name cannot be empty.");
        }else{
        this.managerName = managerName;}
    }
    public String getManagerEmail() {
        return managerEmail;
    }
    public void setManagerEmail(String managerEmail) {
        if ( managerEmail.isEmpty() || !managerEmail.contains("@")) {
            System.out.println("Invalid manager email address.");
        }else{
        this.managerEmail = managerEmail;}
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        if ( phone.isEmpty() || phone.length() < 10) {
            System.out.println("Phone number must be at least 10 digits.");
        }else{
        this.phone = phone;}
    }
    

}
