public class Admission extends Patient{
    private String admissionDate;
    private String roomNumber;
    private double roomCharges;

    public Admission(String admissionDate, double roomCharges, String roomNumber, int age, String contactNumber, String gender, String patientName, String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(age, contactNumber, gender, patientName, nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.admissionDate = admissionDate;
        this.roomCharges = roomCharges;
        this.roomNumber = roomNumber;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        if(admissionDate.isEmpty()){
            System.out.println("Admission date cannot be empty");
        }
        else{
        this.admissionDate = admissionDate;}
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        if(roomNumber.isEmpty()){
            System.out.println("Room number cannot be empty");
        }
        else{
        this.roomNumber = roomNumber;}
    }

    public double getRoomCharges() {
        return roomCharges;
    }

    public void setRoomCharges(double roomCharges) {
        if(roomCharges<0){
            System.out.println("Room charges cannot be negative");
        }
        else{
        this.roomCharges = roomCharges;}
    }


}
