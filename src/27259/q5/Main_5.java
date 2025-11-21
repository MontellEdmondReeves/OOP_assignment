
import java.util.Scanner;

public class Main_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("id:");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("createdDate:");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate:");
        String updatedDate = scanner.nextLine();
        System.out.print("companyAddress:");
        String companyAddress = scanner.nextLine();
        System.out.print("companyName:");
        String companyName = scanner.nextLine();
        System.out.print("phoneNumber:");
        String phoneNumber = scanner.nextLine();
        System.out.print("branchName:");
        String branchName = scanner.nextLine();
        System.out.print("locationCode:");
        String locationCode = scanner.nextLine();
        System.out.print("vehicleType:");
        String vehicleType = scanner.nextLine();
        System.out.print("registrationNumber:");
        String registrationNumber = scanner.nextLine();
        System.out.print("dailyRate:");
        double dailyRate = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("customerName:");
        String customerName = scanner.nextLine();
        System.out.print("licenseNumber:");
        String licenseNumber = scanner.nextLine();
        System.out.print("contactNumber:");
        String contactNumber = scanner.nextLine();
        System.out.print("rentalDate:");
        String rentalDate = scanner.nextLine();
        System.out.print("returnDate:");
        String returnDate = scanner.nextLine();
        System.out.print("rentalDays:");
        int rentalDays = scanner.nextInt();
        scanner.nextLine();
        System.out.print("rentalCharge:");
        double rentalCharge = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("penaltyCharge:");
        double penaltyCharge = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("paymentMode:");
        String paymentMode = scanner.nextLine();
        System.out.print("transactionId:");
        int transactionId = scanner.nextInt();
        scanner.nextLine();
        double totalCharge = rentalCharge + penaltyCharge;
        RentalRecord record = new RentalRecord(paymentMode, transactionId, rentalCharge, penaltyCharge, rentalDate, returnDate, rentalDays, customerName, licenseNumber, contactNumber, vehicleType, registrationNumber, dailyRate, branchName, locationCode, companyAddress, companyName, phoneNumber, id, createdDate, updatedDate, totalCharge);
        record.setId(id);
        record.setCreatedDate(createdDate);
        record.setUpdatedDate(updatedDate);
        record.setCompanyAddress(companyAddress);
        record.setCompanyName(companyName);
        record.setPhoneNumber(phoneNumber);
        record.setBranchName(branchName);
        record.setLocationCode(locationCode);
        record.setVehicleType(vehicleType);
        record.setRegistrationNumber(registrationNumber);
        record.setDailyRate(dailyRate);
        record.setCustomerName(customerName);
        record.setLicenseNumber(licenseNumber);
        record.setContactNumber(contactNumber);
        record.setRentalDate(rentalDate);
        record.setReturnDate(returnDate);
        record.setRentalDays(rentalDays);
        record.setRentalCharge(rentalCharge);
        record.setPenaltyCharge(penaltyCharge);
        record.setPaymentMode(paymentMode);
        record.setTransactionId(transactionId);

        System.out.println("27259: Total Charge: " + record.calculateTotalCharge());



    }
}
