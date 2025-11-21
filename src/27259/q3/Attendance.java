public class Attendance extends Employee {
    private int presentDays;
    private int totalDays;
    private int leaveDays;

    public Attendance(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, int employeeId, String designation, String contactNumber, int presentDays, int totalDays, int leaveDays) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, employeeName, employeeId, designation, contactNumber);
        this.presentDays = presentDays;
        this.totalDays = totalDays;
        this.leaveDays = leaveDays;
    }

    public int getPresentDays() {
        return presentDays;
    }
    public void setPresentDays(int presentDays) {
        if ( presentDays < 0 || presentDays > totalDays) {
            System.out.println("Present days must be between 0 and total days.");
        }else{
        this.presentDays = presentDays;}
    }
    public int getTotalDays() {
        return totalDays;
    }
    public void setTotalDays(int totalDays) {
        if ( totalDays <= 0) {
            System.out.println("Total days must be a positive integer.");
        }else{
        this.totalDays = totalDays;}
    }
    public int getLeaveDays() {
        return leaveDays;
    }
    public void setLeaveDays(int leaveDays) {
        if ( leaveDays < 0 || leaveDays > totalDays) {
            System.out.println("Leave days must be between 0 and total days.");
        }else{
        this.leaveDays = leaveDays;}
    }
    

}
