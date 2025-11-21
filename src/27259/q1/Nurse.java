public class Nurse extends Doctor{
    private String nurseName;
    private String shift;
    private int yearsOfExperience;

    public Nurse(String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.nurseName = nurseName;
        this.shift = shift;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getNurseName() {
        return nurseName;
    }

    public void setNurseName(String nurseName) {
        if(nurseName.isEmpty()){
            System.out.println("Nurse name cannot be empty");
        }
        else{
        this.nurseName = nurseName;}
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        if(shift.isEmpty() || (!shift.equalsIgnoreCase("day") && !shift.equalsIgnoreCase("night"))){
            System.out.println("Invalid shift. Must be 'day' or 'night'");
        }
        else{
        this.shift = shift;}
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if(yearsOfExperience<0){
            System.out.println("Years of experience cannot be negative");
        }
        else{
        this.yearsOfExperience = yearsOfExperience;}
    }

}
