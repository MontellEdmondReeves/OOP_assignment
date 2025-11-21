public class Bill extends Treatment{
private double doctorFee;
private double medicineCost;
private double totalBill;

    public Bill(double doctorFee, double medicineCost, String diagnosis, double treatmentCost, String treatmentGiven, String admissionDate, double roomCharges, String roomNumber, int age, String contactNumber, String gender, String patientName, String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(diagnosis, treatmentCost, treatmentGiven, admissionDate, roomCharges, roomNumber, age, contactNumber, gender, patientName, nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
        this.totalBill = doctorFee + medicineCost;}

    public double getDoctorFee() {
        return doctorFee;
    }

    public void setDoctorFee(double doctorFee) {
        if(doctorFee<0){
            System.out.println("Doctor fee cannot be negative");
        }
        else{
        this.doctorFee = doctorFee;}
    }

    public double getMedicineCost() {
        return medicineCost;
    }

    public void setMedicineCost(double medicineCost) {
        if(medicineCost<0){
            System.out.println("Medicine cost cannot be negative");
        }
        else{
        
        this.medicineCost = medicineCost;}
    }

}
