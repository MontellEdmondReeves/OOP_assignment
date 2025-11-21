public class Withdrawal extends Transaction {
    private double withdrawalAmount;
    private String withdrawalDate;
    public Withdrawal(double withdrawalAmount, String withdrawalDate, String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.withdrawalAmount = withdrawalAmount;
        this.withdrawalDate = withdrawalDate;
    }
    public double getWithdrawalAmount() {
        return withdrawalAmount;
    }
    public void setWithdrawalAmount(double withdrawalAmount) {
        if(withdrawalAmount<=0){
            System.out.println("Withdrawal amount must be positive");
        }
        else{
        this.withdrawalAmount = withdrawalAmount;
        }
    }
    public String getWithdrawalDate() {
        return withdrawalDate;
    }
    public void setWithdrawalDate(String withdrawalDate) {
        if(withdrawalDate.isEmpty()){
            System.out.println("Please enter a withdrawal date");
        }
        else{
        this.withdrawalDate = withdrawalDate;
        }
    }
}
