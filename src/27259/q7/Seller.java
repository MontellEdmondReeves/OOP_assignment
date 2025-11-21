public class Seller extends Property {
    private String sellerName;
    private String contactNumber;
    public Seller(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price, String sellerName, String contactNumber) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price);
        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }
    public String getSellerName() {
        return sellerName;
    }
    public void setSellerName(String sellerName) {
        if(sellerName.isEmpty()){
            System.out.println("Please enter seller name");
        }
        else{
        this.sellerName = sellerName;}
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String contactNumber) {
        if(contactNumber.isEmpty() || contactNumber.length()<10){
            System.out.println("Please enter a valid contact number");
        }
        else{
        this.contactNumber = contactNumber;}
    }

}
