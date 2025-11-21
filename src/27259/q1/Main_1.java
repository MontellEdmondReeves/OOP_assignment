
import java.util.Scanner;

public class Main_1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("id: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("createdDate: ");
            String createdDate = scanner.nextLine();
            System.out.print("updatedDate: ");
            String updatedDate = scanner.nextLine();
            System.out.print("hospitalName: ");
            String hospitalName = scanner.nextLine();
            System.out.print("address: ");
            String address = scanner.nextLine();
            System.out.print("phoneNumber: ");
            String phoneNumber = scanner.nextLine();
            System.out.print("email: ");
            String email = scanner.nextLine();
            System.out.print("departmentCode: ");
            String departmentCode = scanner.nextLine();
            System.out.print("departmentName: ");
            String departmentName = scanner.nextLine();
            System.out.print("doctorEmail: ");
            String doctorEmail = scanner.nextLine();
            System.out.print("doctorName: ");
            String doctorName = scanner.nextLine();
            System.out.print("doctor phone: ");
            String phone = scanner.nextLine();
            System.out.print("specialization: ");
            String specialization = scanner.nextLine();
            System.out.print("nurseName: ");
            String nurseName = scanner.nextLine();
            System.out.print("shift: ");
            String shift = scanner.nextLine();
            System.out.print("yearsOfExperience: ");
            int yearsOfExperience = scanner.nextInt();
            scanner.nextLine();
            System.out.print("patientName: ");
            String patientName = scanner.nextLine();
            System.out.print("gender: ");
            String gender = scanner.nextLine();
            System.out.print("age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("contactNumber: ");
            String contactNumber = scanner.nextLine();
            System.out.print("admissionDate: ");
            String admissionDate = scanner.nextLine();
            System.out.print("roomNumber: ");
            String roomNumber = scanner.nextLine();
            System.out.print("roomCharges: ");
            double roomCharges = scanner.nextDouble();
            System.out.print("diagnosis: ");
            String diagnosis = scanner.nextLine();
            System.out.print("treatmentGiven: ");
            String treatmentGiven = scanner.nextLine();
            System.out.print("treatmentCost: ");
            double treatmentCost = scanner.nextDouble();
            System.out.print("doctorFee: ");
            double doctorFee = scanner.nextDouble();
            System.out.print("medicineCost: ");
            double medicineCost = scanner.nextDouble();
            HospitalRecord record = new HospitalRecord(doctorFee, medicineCost, diagnosis, treatmentCost, treatmentGiven, admissionDate, roomCharges, roomNumber, age, contactNumber, gender, patientName, nurseName, shift, yearsOfExperience, doctorEmail, doctorName, phone, specialization, address, departmentCode, departmentName, email, hospitalName, phoneNumber, id, createdDate, updatedDate);
            record.setId(id);
            record.setCreatedDate(createdDate);
            record.setUpdatedDate(updatedDate);
            record.setHospitalName(hospitalName);
            record.setAddress(address);
            record.setPhoneNumber(phoneNumber);
            record.setEmail(email);
            record.setDepartmentCode(departmentCode);
            record.setDepartmentName(departmentName);
            record.setDoctorEmail(doctorEmail);
            record.setDoctorName(doctorName);
            record.setPhone(phone);
            record.setSpecialization(specialization);
            record.setNurseName(nurseName);
            record.setShift(shift);
            record.setYearsOfExperience(yearsOfExperience);
            record.setPatientName(patientName);
            record.setGender(gender);
            record.setAge(age);
            record.setContactNumber(contactNumber);
            record.setAdmissionDate(admissionDate);
            record.setRoomNumber(roomNumber);
            record.setRoomCharges(roomCharges);
            record.setDiagnosis(diagnosis);
            record.setTreatmentGiven(treatmentGiven);
            record.setTreatmentCost(treatmentCost);
            record.setDoctorFee(doctorFee);
            record.setMedicineCost(medicineCost);

            double totalBill = record.generateBill();
            System.out.println("27259: Total Bill: " + totalBill);


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
