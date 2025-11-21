

public class Salary extends Deduction{
    private double basicSalary;
    private double grossSalary;
    private double netSalary;

    public Salary(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, int employeeId, String designation, String contactNumber, int presentDays, int totalDays, int leaveDays, double housingAllowance, double transportAllowance, double taxDeduction, double loanDeduction, double basicSalary, double grossSalary, double netSalary) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, employeeName, employeeId, designation, contactNumber, presentDays, totalDays, leaveDays, housingAllowance, transportAllowance, taxDeduction, loanDeduction);
        this.basicSalary = basicSalary;
        this.grossSalary = grossSalary;
        this.netSalary = netSalary;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
    public void setBasicSalary(double basicSalary) {
        if ( basicSalary < 0) {
            System.out.println("Basic salary cannot be negative.");
        }else{
        this.basicSalary = basicSalary;}
    }
    public double getGrossSalary() {
        return grossSalary;
    }
    public void setGrossSalary(double grossSalary) {
        if ( grossSalary < 0) {
            System.out.println("Gross salary cannot be negative.");
        }else{
        this.grossSalary = grossSalary;}
    }
    public double getNetSalary() {
        return netSalary;
    }
    public void setNetSalary(double netSalary) {
        if ( netSalary < 0) {
            System.out.println("Net salary cannot be negative.");
        }else{
        this.netSalary = netSalary;}
    }
    

}
