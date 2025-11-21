import java.util.Scanner;

public class Main_3
{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    try{
    System.out.print("id: ");
    int id = scanner.nextInt();
    scanner.nextLine();
    System.out.print("createdDate: ");
    String createdDate = scanner.nextLine();
    System.out.print("updatedDate: ");
    String updatedDate = scanner.nextLine();
    System.out.print("CompanyName: ");
    String companyName = scanner.nextLine();
    System.out.print("address: ");
    String address = scanner.nextLine();
    System.out.print("phoneNumber: ");
    String phoneNumber = scanner.nextLine();
    System.out.print("email: ");
    String email = scanner.nextLine();
    System.out.print("departmentCode: ");
    String departmentCode = scanner.nextLine();
    System.out.print("departmentName: ");
    String departmentName = scanner.nextLine();
    System.out.print("projectName: ");
    String projectName = scanner.nextLine();
    System.out.print("managerEmail: ");
    String managerEmail = scanner.nextLine();
    System.out.print("managerName: ");
    String managerName = scanner.nextLine();
    System.out.print("phone: ");
    String phone = scanner.nextLine();
    System.out.print("employeeName: ");
    String employeeName = scanner.nextLine();
    System.out.print("employeeID: ");
    int employeeID = scanner.nextInt();
    scanner.nextLine();
    System.out.print("position: ");
    String position = scanner.nextLine();
    System.out.print("contactNumber: ");
    System.out.print("presentDays: ");
    int presentDays = scanner.nextInt();
    scanner.nextLine();
    System.out.print("TotalDays: ");
    int totalDays = scanner.nextInt();
    scanner.nextLine();
    System.out.print("leaveDays: ");
    int leaveDays = scanner.nextInt();
    scanner.nextLine();
    String contactNumber = scanner.nextLine();
    System.out.print("housingAllowance");
    double housingAllowance = scanner.nextDouble();
    System.out.print("transportAllowance: ");
    double transportAllowance = scanner.nextDouble();
    System.out.print("taxDeductions: ");
    double taxDeductions = scanner.nextDouble();
    System.out.print("loandeduction: ");
    double loandeduction = scanner.nextDouble();
    System.out.print("basicSalary: ");
    double basicSalary = scanner.nextDouble();
    System.out.println("grossSalary");
    double grossSalary = scanner.nextDouble();
    System.out.print("netSalary: ");
    double netSalary = scanner.nextDouble();
    PayrollRecord payrollRecord = new PayrollRecord(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode,managerName, managerEmail, phone, employeeName, employeeID, position, contactNumber, totalDays, presentDays, leaveDays, housingAllowance, transportAllowance, taxDeductions, loandeduction, basicSalary, grossSalary, netSalary);
    payrollRecord.setId(id);
    payrollRecord.setCreatedDate(createdDate);
    payrollRecord.setUpdatedDate(updatedDate);
    payrollRecord.setCompanyName(companyName);
    payrollRecord.setAddress(address);
    payrollRecord.setPhoneNumber(phoneNumber);
    payrollRecord.setEmail(email);
    payrollRecord.setDepartmentCode(departmentCode);
    payrollRecord.setDepartmentName(departmentName);
    payrollRecord.setEmployeeName(employeeName);
    payrollRecord.setDesignation(position);
    payrollRecord.setContactNumber(contactNumber);
    payrollRecord.setPresentDays(presentDays);
    payrollRecord.setTotalDays(totalDays);
    payrollRecord.setLeaveDays(leaveDays);
    payrollRecord.setHousingAllowance(housingAllowance);
    payrollRecord.setTransportAllowance(transportAllowance);
    payrollRecord.setTaxDeduction(taxDeductions);
    payrollRecord.setLoanDeduction(loandeduction);
    payrollRecord.setBasicSalary(basicSalary);
    payrollRecord.setGrossSalary(grossSalary);
    payrollRecord.setNetSalary(netSalary);
    System.out.println("27259: Net Salary: " + payrollRecord.calculateNetSalary());

} catch (Exception e) {
    System.out.println("Invalid input. Please try again.");
}}
}
