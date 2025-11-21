public class Customer_6 extends Account {
    private String customerName;
    private String email;
    private String phoneNumber;
    public Customer_6(String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        if(customerName.isEmpty()){
            System.out.println("Please enter a customer name");
        }
        else{
        this.customerName = customerName;
        }
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if(email.isEmpty() || !email.contains("@")){
            System.out.println("Invalid Email");
        }
        else{
        this.email = email;
        }
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.isEmpty() || phoneNumber.length()!=10){
            System.out.println("Invalid Phone Number");
        }
        else{
        this.phoneNumber = phoneNumber;
        }
    }
    

}
