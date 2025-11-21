public class Deposit extends Transaction {
    private double depositAmount;
    private String depositDate;
    public Deposit(double depositAmount, String depositDate, String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
    }
    public double getDepositAmount() {
        return depositAmount;
    }
    public void setDepositAmount(double depositAmount) {
        if(depositAmount<=0){
            System.out.println("Deposit amount must be positive");
        }
        else{
        this.depositAmount = depositAmount;
        }
    }
    public String getDepositDate() {
        return depositDate;
    }
    public void setDepositDate(String depositDate) {
        if(depositDate.isEmpty()){
            System.out.println("Please enter a deposit date");
        }
        else{
        this.depositDate = depositDate;
        }
    }
    

}
