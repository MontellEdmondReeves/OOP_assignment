public class Commission extends Payment {
    private double commissionRate;
    private double commissionAmount;
    public Commission(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price, String sellerName, String contactNumber, String buyerName, String buyerEmail, String agreementDate, String terms, String paymentDate, double paymentAmount, double commissionRate, double commissionAmount) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, buyerEmail, agreementDate, terms, paymentDate, paymentAmount);
        this.commissionRate = commissionRate;
        this.commissionAmount = commissionAmount;
    }
    public double getCommissionRate() {
        return commissionRate;
    }
    public void setCommissionRate(double commissionRate) {
        if(commissionRate<0){
            System.out.println("Invalid commission rate");
        }
        else{
        this.commissionRate = commissionRate;}
    }
    public double getCommissionAmount() {
        return commissionAmount;
    }
    public void setCommissionAmount(double commissionAmount) {
        if(commissionAmount<0){
            System.out.println("Invalid commission amount");
        }
        else{
        this.commissionAmount = commissionAmount;}
    }
    

}
