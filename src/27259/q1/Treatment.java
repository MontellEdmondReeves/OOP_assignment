public class Treatment extends Admission {
    private String diagnosis;
    private String treatmentGiven;
    private double treatmentCost;

    public Treatment(String diagnosis, double treatmentCost, String treatmentGiven, String admissionDate, double roomCharges, String roomNumber, int age, String contactNumber, String gender, String patientName, String nurseName, String shift, int yearsOfExperience, String doctorEmail, String doctorName, String phone, String specialization, String address, String departmentCode, String departmentName, String email, String hospitalName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(admissionDate, roomCharges, roomNumber, age, contactNumber, gender, patientName, nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
        this.diagnosis = diagnosis;
        this.treatmentCost = treatmentCost;
        this.treatmentGiven = treatmentGiven;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        if(diagnosis.isEmpty()){
            System.out.println("Diagnosis cannot be empty");
        }
        else{
        this.diagnosis = diagnosis;}
    }

    public String getTreatmentGiven() {
        return treatmentGiven;
    }

    public void setTreatmentGiven(String treatmentGiven) {
        if(treatmentGiven.isEmpty()){
            System.out.println("Treatment given cannot be empty");
        }
        else{
        this.treatmentGiven = treatmentGiven;}
    }

    public double getTreatmentCost() {
        return treatmentCost;
    }

    public void setTreatmentCost(double treatmentCost) {
        if(treatmentCost<0){
            System.out.println("Treatment cost cannot be negative");
        }
        else{
        
        this.treatmentCost = treatmentCost;}
    }

}
