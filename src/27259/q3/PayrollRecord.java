public class PayrollRecord extends Salary {
    public PayrollRecord(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, String managerEmail, String phone, String name, int employeeId, String designation, String contactNumber, int presentDays, int totalDays, int leaveDays, double housingAllowance, double transportAllowance, double taxDeduction, double loanDeduction, double basicSalary, double grossSalary, double netSalary) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, employeeName, employeeId, designation, contactNumber, presentDays, totalDays, leaveDays, housingAllowance, transportAllowance, taxDeduction, loanDeduction, basicSalary, grossSalary, netSalary);
    }

    public double calculateNetSalary(){
        double total = getBasicSalary() + getHousingAllowance() + getTransportAllowance() - getLoanDeduction() - getTaxDeduction();
        return total;
    }
}
