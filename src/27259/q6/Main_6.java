
import java.util.Scanner;

public class Main_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("createdDate: ");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate: ");
        String updatedDate = scanner.nextLine();
        System.out.print("bankName: ");
        String bankName = scanner.nextLine();
        System.out.print("branchCode: ");
        String branchCode = scanner.nextLine();
        System.out.print("address: ");
        String address = scanner.nextLine();
        System.out.print("accountNumber: ");
        String accountNumber = scanner.nextLine();
        System.out.print("accountType: ");
        String accountType = scanner.nextLine();
        System.out.print("balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("customerName: ");
        String customerName = scanner.nextLine();
        System.out.print("email: ");
        String email = scanner.nextLine();
        System.out.print("phoneNumber: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("transactionId: ");
        String transactionId = scanner.nextLine();
        System.out.print("transactionType: ");
        String transactionType = scanner.nextLine();
        System.out.print("amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("withdrawalAmount: ");
        double withdrawalAmount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("withdrawalDate: ");
        String withdrawalDate = scanner.nextLine();
        System.out.print("loanAmount: ");
        double loanAmount = scanner.nextDouble();
        System.out.print("interestRate: ");
        double interestRate = scanner.nextDouble();
        System.out.print("duration: ");
        double duration = scanner.nextDouble();
        System.out.print("paymentAmount: ");
        double paymentAmount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("paymentDate: ");
        String paymentDate = scanner.nextLine();
        AccountRecord accountRecord = new AccountRecord(paymentAmount, paymentDate, loanAmount, interestRate, duration, withdrawalAmount, withdrawalDate, transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        accountRecord.setId(id);
        accountRecord.setCreatedDate(createdDate);
        accountRecord.setUpdatedDate(updatedDate);
        accountRecord.setBankName(bankName);
        accountRecord.setBranchCode(branchCode);
        accountRecord.setAddress(address);
        accountRecord.setAccountNumber(accountNumber);
        accountRecord.setAccountType(accountType);
        accountRecord.setBalance(balance);
        accountRecord.setCustomerName(customerName);
        accountRecord.setEmail(email);
        accountRecord.setPhoneNumber(phoneNumber);
        accountRecord.setTransactionId(transactionId);
        accountRecord.setTransactionType(transactionType);
        accountRecord.setAmount(amount);
        accountRecord.setWithdrawalAmount(withdrawalAmount);
        accountRecord.setWithdrawalDate(withdrawalDate);
        accountRecord.setLoanAmount(loanAmount);
        accountRecord.setInterestRate(interestRate);
        accountRecord.setDuration(duration);
        accountRecord.setPaymentAmount(paymentAmount);
        accountRecord.setPaymentDate(paymentDate);
        double interest = accountRecord.calculateInterest();
        System.out.println("27259: Calculated Interest: " + interest);
        
    }
}
