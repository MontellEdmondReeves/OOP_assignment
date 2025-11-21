public class Payment extends Loan {
    private double paymentAmount;
    private String paymentDate;
    public Payment(double paymentAmount, String paymentDate, double loanAmount, double interestRate, double duration, double withdrawalAmount, String withdrawalDate, String transactionId, String transactionType, double amount, String customerName, String email, String phoneNumber, String accountNumber, String accountType, double balance, String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(loanAmount, interestRate, duration, withdrawalAmount, withdrawalDate, transactionId, transactionType, amount, customerName, email, phoneNumber, accountNumber, accountType, balance, address, bankName, branchCode, id, createdDate, updatedDate);
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }
    public double getPaymentAmount() {
        return paymentAmount;
    }
    public void setPaymentAmount(double paymentAmount) {
        if(paymentAmount<=0){
            System.out.println("Payment amount must be positive");
        }
        else{
        this.paymentAmount = paymentAmount;
        }
    }
    public String getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(String paymentDate) {
        if(paymentDate.isEmpty()){
            System.out.println("Please enter a payment date");
        }
        else{
        this.paymentDate = paymentDate;
        }
    }
    

}
