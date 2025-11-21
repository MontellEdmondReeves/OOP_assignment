public class Department_3 extends Company {
    private String departmentName;
    private String departmentCode;
    public Department_3(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email);
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public void setDepartmentName(String departmentName) {
        if ( departmentName.isEmpty() || departmentName.length() < 3) {
            System.out.println("Department name must be at least 3 characters long.");
        }else{
        this.departmentName = departmentName;}
    }
    public String getDepartmentCode() {
        return departmentCode;
    }
    public void setDepartmentCode(String departmentCode) {
        if ( departmentCode.isEmpty() || departmentCode.length() < 3) {
            System.out.println("Department code must be at least 3 characters long.");
        }else{
        this.departmentCode = departmentCode;}
    }
    


}
