public class Department extends Hospital{
    private String departmentName;
    private String departmentCode;
    public Department(String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(address, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public void setDepartmentName(String departmentName) {
        if(departmentName.isEmpty() || departmentName.length()<3){
            System.out.println("Invalid department name");
        }
        else{
        this.departmentName = departmentName;}
    }
    public String getDepartmentCode() {
        return departmentCode;
    }
    public void setDepartmentCode(String departmentCode) {
        if(departmentCode.isEmpty()|| departmentCode.length()<3){
            System.out.println("Department code is invalid");
        }
        else{
        this.departmentCode = departmentCode;}
    }
    
}
