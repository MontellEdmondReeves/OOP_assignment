
import java.util.Scanner;

public class Main_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("createdDate: ");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate: ");
        String updatedDate = scanner.nextLine();
        System.out.print("agencyName: ");
        String agencyName = scanner.nextLine();
        System.out.print("location: ");
        String location = scanner.nextLine();
        System.out.print("phoneNumber: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("agentName: ");
        String agentName = scanner.nextLine();
        System.out.print("email: ");
        String email = scanner.nextLine();
        System.out.print("licenseNumber: ");
        String licenseNumber = scanner.nextLine();
        System.out.print("propertyCode: ");
        String propertyCode = scanner.nextLine();
        System.out.print("propertyType: ");
        String propertyType = scanner.nextLine();
        System.out.print("price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("sellerName: ");
        String sellerName = scanner.nextLine();
        System.out.print("contactNumber: ");
        String contactNumber = scanner.nextLine();
        System.out.print("buyerName: ");
        String buyerName = scanner.nextLine();
        System.out.print("buyerEmail: ");
        String buyerEmail = scanner.nextLine();
        System.out.print("agreementDate: ");
        String agreementDate = scanner.nextLine();
        System.out.print("terms: ");
        String terms = scanner.nextLine();
        System.out.print("paymentDate: ");
        String paymentDate = scanner.nextLine();
        System.out.print("paymentAmount: ");
        double paymentAmount = scanner.nextDouble();
        System.out.print("commissionRate: ");
        double commissionRate = scanner.nextDouble();
        System.out.print("commissionAmount: ");
        double commissionAmount = scanner.nextDouble();
        RealEstateRecord record = new RealEstateRecord(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, buyerEmail, agreementDate, terms, paymentDate, paymentAmount, commissionRate, commissionAmount);
        double calculatedCommission = record.calculateCommission();
        record.setId(id);
        record.setCreatedDate(createdDate);
        record.setUpdatedDate(updatedDate);
        record.setAgencyName(agencyName);
        record.setLocation(location);
        record.setPhoneNumber(phoneNumber);
        record.setAgentName(agentName);
        record.setEmail(email);
        record.setLicenseNumber(licenseNumber);
        record.setPropertyCode(propertyCode);
        record.setPropertyType(propertyType);
        record.setPrice(price);
        record.setSellerName(sellerName);
        record.setContactNumber(contactNumber);
        record.setBuyerName(buyerName);
        record.setBuyerEmail(buyerEmail);
        record.setAgreementDate(agreementDate);
        record.setTerms(terms);
        record.setPaymentDate(paymentDate);
        record.setpaymentAmount(paymentAmount);
        record.setCommissionRate(commissionRate);
        record.setCommissionAmount(commissionAmount);
        System.out.println("27259: Calculated Commission: " + calculatedCommission);
        
    }
}
