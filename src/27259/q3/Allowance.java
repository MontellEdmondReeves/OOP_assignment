public class Allowance extends Attendance {
    private double housingAllowance;
    private double transportAllowance;

    public Allowance(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String employeeName, int employeeId, String designation, String contactNumber, int presentDays, int totalDays, int leaveDays, double housingAllowance, double transportAllowance) {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, employeeName, employeeId, designation, contactNumber, presentDays, totalDays, leaveDays);
        this.housingAllowance = housingAllowance;
        this.transportAllowance = transportAllowance;
    }

    public double getHousingAllowance() {
        return housingAllowance;
    }
    public void setHousingAllowance(double housingAllowance) {
        if ( housingAllowance < 0) {
            System.out.println("Housing allowance cannot be negative.");
        }else{
        this.housingAllowance = housingAllowance;}
    }
    public double getTransportAllowance() {
        return transportAllowance;
    }
    public void setTransportAllowance(double transportAllowance) {
        if ( transportAllowance < 0) {
            System.out.println("Transport allowance cannot be negative.");
        }else{
        this.transportAllowance = transportAllowance;}
    }
    

}
