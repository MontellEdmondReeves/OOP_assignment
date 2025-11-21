public final class HospitalRecord extends Bill{

    public HospitalRecord(double doctorFee, double medicineCost, String diagnosis, double treatmentCost, String treatmentGiven, String admissionDate, double roomCharges, String roomNumber, int age, String contactNumber, String gender, String patientName, String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(doctorFee, medicineCost, diagnosis, treatmentCost, treatmentGiven, admissionDate, roomCharges, roomNumber, age, contactNumber, gender, patientName, nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
    }
    public double generateBill(){
        double total = getRoomCharges() + getTreatmentCost() + getDoctorFee() + getMedicineCost();
        return total;
    }


}
