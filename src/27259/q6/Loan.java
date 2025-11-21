public class Loan extends Withdrawal {
    private double loanAmount;
    private double interestRate;
    private double duration;
    public Loan(double loanAmount, double interestRate, double duration, double withdrawalAmount, String withdrawalDate, String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(withdrawalAmount, withdrawalDate, transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }
    public double getLoanAmount() {
        return loanAmount;
    }
    public void setLoanAmount(double loanAmount) {
        if(loanAmount<=0){
            System.out.println("Loan amount must be positive");
        }
        else{
        this.loanAmount = loanAmount;
        }
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        if(interestRate<=0){
            System.out.println("Interest rate must be positive");
        }
        else{
        this.interestRate = interestRate;
        }
    }   
    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        if(duration<=0){
            System.out.println("Duration must be positive");
        }
        else{
        this.duration = duration;
        }
    }
    

}
