public class Company extends Entity_5{
    private String companyName;
    private String companyAddress;
    private String phoneNumber;

    public Company(String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.companyAddress = companyAddress;
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
    }
    public String getCompanyName() {
        return companyName;
    }
    public String getCompanyAddress() {
        return companyAddress;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setCompanyName(String companyName) {
        if(companyName.isEmpty()){
            System.out.println("Company name cannot be empty.");
        } else{
        this.companyName = companyName;
        }}
    public void setCompanyAddress(String companyAddress) {
        if(companyAddress.isEmpty()){
            System.out.println("Company address cannot be empty.");
        } else{
        this.companyAddress = companyAddress;}}
        public void setPhoneNumber(String phoneNumber) {
            if(phoneNumber.isEmpty()||phoneNumber.length()<10){
                System.out.println("Phone number is invalid.");
            } else{
            this.phoneNumber = phoneNumber;
            }}


}
