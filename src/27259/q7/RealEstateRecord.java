public class RealEstateRecord extends Commission{
    public RealEstateRecord(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price, String sellerName, String contactNumber, String buyerName, String buyerEmail, String agreementDate, String terms, String paymentDate, double paymentAmount, double commissionRate, double commissionAmount) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, buyerEmail, agreementDate, terms, paymentDate, paymentAmount, commissionRate, commissionAmount);
    }
    public double calculateCommission(){
        return (getpaymentAmount() * getCommissionRate()) / 100;
    }
    

}
