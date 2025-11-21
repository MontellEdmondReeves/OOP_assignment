public class Deduction extends Allowance {
    private double taxDeduction;
    private double loanDeduction;

    public Deduction(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, int employeeId, String designation, String contactNumber, int presentDays, int totalDays, int leaveDays, double housingAllowance, double transportAllowance, double taxDeduction, double loanDeduction) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, employeeName, employeeId, designation, contactNumber, presentDays, totalDays, leaveDays, housingAllowance, transportAllowance);
        this.taxDeduction = taxDeduction;
        this.loanDeduction = loanDeduction;
    }

    public double getTaxDeduction() {
        return taxDeduction;
    }
    public void setTaxDeduction(double taxDeduction) {
        if ( taxDeduction < 0) {
            System.out.println("Tax deduction cannot be negative.");
        }else{
        this.taxDeduction = taxDeduction;}
    }
    public double getLoanDeduction() {
        return loanDeduction;
    }
    public void setLoanDeduction(double loanDeduction) {
        if ( loanDeduction < 0) {
            System.out.println("Loan deduction cannot be negative.");
        }else{
        this.loanDeduction = loanDeduction;}
    }
    
}
