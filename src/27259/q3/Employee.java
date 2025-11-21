public class Employee extends Department_3 {
    private String employeeName;
    private int employeeId;
    private String designation;
    private String contactNumber;

    public Employee(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, int employeeId, String designation, String contactNumber) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.designation = designation;
        this.contactNumber = contactNumber;
    }

    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        if ( employeeName.isEmpty()) {
            System.out.println("Employee name cannot be empty.");
        }else{
        this.employeeName = employeeName;}
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        if ( employeeId <= 0) {
            System.out.println("Employee ID must be a positive integer.");
        }else{
        this.employeeId = employeeId;}
    }
    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        if ( designation.isEmpty()) {
            System.out.println("Designation cannot be empty.");
        }else{
        this.designation = designation;}
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String contactNumber) {
        if ( contactNumber.isEmpty() || contactNumber.length() < 10) {
            System.out.println("Contact number must be at least 10 digits.");
        }else{
        this.contactNumber = contactNumber;}
    }

}
