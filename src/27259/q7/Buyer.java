public class Buyer extends Seller {
    private String buyerName;
    private String buyerEmail;
    public Buyer(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price, String sellerName, String contactNumber, String buyerName, String buyerEmail) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber);
        this.buyerName = buyerName;
        this.buyerEmail = buyerEmail;
    }
    public String getBuyerName() {
        return buyerName;
    }
    public void setBuyerName(String buyerName) {
        if(buyerName.isEmpty()){
            System.out.println("Please enter buyer name");
        }
        else{
        this.buyerName = buyerName;}
    }
    public String getBuyerEmail() {
        return buyerEmail;
    }
    public void setBuyerEmail(String buyerEmail) {
        if(buyerEmail.isEmpty() || !buyerEmail.contains("@")){
            System.out.println("Please enter a valid buyer email");
        }
        else{
        this.buyerEmail = buyerEmail;}
    }
    

}
