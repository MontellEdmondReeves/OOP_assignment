public class Account extends Bank {
    private String accountNumber;
    private String accountType;
    private double balance;
    public Account(String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(address, bankName, branchCode, id, createdDate, updatedDate);
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        if(accountNumber.isEmpty()){
            System.out.println("Invalid Account Number");
        }
        else{
        this.accountNumber = accountNumber;
        }
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        if(accountType.isEmpty()){
            System.out.println("Please enter an account type");
        }
        else{
        this.accountType = accountType;
        }
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        if(balance<0){
            System.out.println("Balance cannot be negative");
        }
        else{
        this.balance = balance;
        }
    }
    


}
