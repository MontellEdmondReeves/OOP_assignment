

public final class AccountRecord extends Payment{
    public AccountRecord(double paymentAmount, String paymentDate, double loanAmount, double interestRate, double duration, double withdrawalAmount, String withdrawalDate, String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(paymentAmount, paymentDate, loanAmount, interestRate, duration, withdrawalAmount, withdrawalDate, transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
    }
    public double calculateInterest(){
        return (getLoanAmount() * getInterestRate() * getDuration()) / 100;
    }

}
