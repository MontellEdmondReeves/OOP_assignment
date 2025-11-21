
import java.util.Scanner;

public class Main_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
        System.out.print("id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("createdDate: ");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate: ");
        String updatedDate = scanner.nextLine();
        System.out.print("schoolName: ");
        String schoolName = scanner.nextLine();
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
        System.out.print("subject: ");
        String subject = scanner.nextLine();
        System.out.print("teacherEmail: ");
        String teacherEmail = scanner.nextLine();
        System.out.print("teacherName: ");
        String teacherName = scanner.nextLine();
        System.out.print("phone: ");
        String phone = scanner.nextLine();
        System.out.print("studentName: ");
        String studentName = scanner.nextLine();
        System.out.print("rollNumber: ");
        int rollNumber = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("grade: ");
        char grade = scanner.nextLine().charAt(0);
        System.out.print("contactNumber: ");
        String contactNumber = scanner.nextLine();
        System.out.print("courseName: ");
        String courseName = scanner.nextLine();
        System.out.print("courseCode: ");
        String courseCode = scanner.nextLine();
        System.out.print("creditHours: ");
        int creditHours = scanner.nextInt();
        scanner.nextLine();
        System.out.print("examName: ");
        String examName = scanner.nextLine();
        System.out.print("examDate: ");
        String examDate = scanner.nextLine();
        System.out.print("maxMarks: ");
        int maxMarks = scanner.nextInt();
        System.out.print("obtainedMarks: ");
        int obtainedMarks = scanner.nextInt();
        scanner.nextLine();
        System.out.print("remarks: ");
        String remarks = scanner.nextLine();
        System.out.print("tuitionFee: ");
        double tuitionFee = scanner.nextDouble();
        System.out.print("examFee: ");
        double examFee = scanner.nextDouble();
        double totalFee = tuitionFee + examFee;
        StudentRecord studentRecord = new StudentRecord(0.0, tuitionFee, examFee, totalFee, obtainedMarks, remarks, address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, examDate, maxMarks);
        studentRecord.setId(id);
        studentRecord.setCreatedDate(createdDate);
        studentRecord.setUpdatedDate(updatedDate);
        studentRecord.setAddress(address);
        studentRecord.setPhoneNumber(phoneNumber);
        studentRecord.setEmail(email);
        studentRecord.setDepartmentCode(departmentCode);
        studentRecord.setDepartmentName(departmentName);
        studentRecord.setSubject(subject);
        studentRecord.setTeacherEmail(teacherEmail);
        studentRecord.setTeacherName(teacherName);
        studentRecord.setPhone(phone);
        studentRecord.setStudentName(studentName);
        studentRecord.setRollNumber(rollNumber);
        studentRecord.setGrade(grade);
        studentRecord.setContactNumber(contactNumber);
        studentRecord.setCourseName(courseName);
        studentRecord.setCourseCode(courseCode);
        studentRecord.setCreditHours(creditHours);
        studentRecord.setExamName(examName);
        studentRecord.setExamDate(examDate);
        studentRecord.setmaxMarks(maxMarks);
        studentRecord.setObtainedMarks(obtainedMarks);
        studentRecord.setRemarks(remarks);
        studentRecord.setTuitionFee(tuitionFee);
        studentRecord.setExamFee(examFee);
        studentRecord.setTotalFee(totalFee);
        double averageMarks = studentRecord.calculateAverageMarks();
        System.out.println("27259: Average Marks: " + averageMarks);}
        catch(Exception e){
            System.out.println("Invalid input provided. Please check and try again.");
        }
        finally{

        scanner.close();
        }
    }
}
