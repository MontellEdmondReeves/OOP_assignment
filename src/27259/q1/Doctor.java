public class Doctor extends Department_3 {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String phone;

    public Doctor(String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.doctorEmail = doctorEmail;
        this.doctorName = doctorName;
        this.phone = phone;
        this.specialization = specialization;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        if(doctorName.isEmpty()){
            System.out.println("Doctor name cannot be empty");
        }
        else{
        
        this.doctorName = doctorName;}
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if(specialization.isEmpty()){
            System.out.println("Specialization cannot be empty");
        }
        else{
        this.specialization = specialization;}
    }

    public String getDoctorEmail() {
        return doctorEmail;
    }

    public void setDoctorEmail(String doctorEmail) {
        if(doctorEmail.isEmpty() || !doctorEmail.contains("@")){
            System.out.println("Invalid doctor email");
        }
        else{
        
        this.doctorEmail = doctorEmail;}
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if(phone.isEmpty() || phone.length()<10){
            System.out.println("Invalid phone number");
        }
        else{
        this.phone = phone;}
    }


}
