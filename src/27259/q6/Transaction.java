public class Transaction extends Customer_6 {
    private String transactionId;
    private String transactionType;
    private double amount;
    public Transaction(String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public void setTransactionId(String transactionId) {
        if(transactionId.isEmpty()){
            System.out.println("Invalid Transaction ID");
        }
        else{
        this.transactionId = transactionId;
        }
    }
    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        if(transactionType.isEmpty()){
            System.out.println("Please enter a transaction type");
        }
        else{
        this.transactionType = transactionType;
        }
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        if(amount<=0){
            System.out.println("Amount must be positive");
        }
        else{
        this.amount = amount;
        }
    }

}
