public class Payment extends Agreement {
    private String paymentDate;
    private double paymentAmount;
    public Payment(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price, String sellerName, String contactNumber, String buyerName, String buyerEmail, String agreementDate, String terms, String paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, buyerEmail, agreementDate, terms);
        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }
    public String getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(String paymentDate) {
        if(paymentDate.isEmpty()){
            System.out.println("Please enter payment date");
        }
        else{
        this.paymentDate = paymentDate;}
    }
    public double getpaymentAmount() {
        return paymentAmount;
    }
    public void setpaymentAmount(double paymentAmount) {
        if(paymentAmount<=0){
            System.out.println("Invalid paymentAmount");
        }
        else{
        this.paymentAmount = paymentAmount;}
    }

}
