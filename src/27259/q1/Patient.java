public class Patient extends Nurse{
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    public Patient(int age, String contactNumber, String gender, String patientName, String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.age = age;
        this.contactNumber = contactNumber;
        this.gender = gender;
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        if(patientName.isEmpty()){
            System.out.println("Patient name cannot be empty");
        }
        else{
        this.patientName = patientName;}
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age<0){
            System.out.println("Age cannot be negative");
        }
        else{
        this.age = age;}
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if(gender.isEmpty() || !gender.equalsIgnoreCase("male") || !gender.equalsIgnoreCase("female") || !gender.equalsIgnoreCase("other")){
            System.out.println("invalid gender");}
            else{
        this.gender = gender;}
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if(contactNumber.isEmpty() || contactNumber.length()<10){
            System.out.println("Invalid contact number");
        }
        else{
        this.contactNumber = contactNumber;}
    }

}
