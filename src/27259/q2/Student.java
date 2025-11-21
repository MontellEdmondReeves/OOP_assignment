public class Student extends Teacher{
    private String studentName;
    private int rollNumber;
    private char grade;
    private String contactNumber;
    public Student(String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber) {
        super(address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone);
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.contactNumber = contactNumber;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        if(studentName.isEmpty()){
            System.out.println("Invalid student name");
        }
        else{
        this.studentName = studentName;}
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(int rollNumber) {
        if(rollNumber<=0){
            System.out.println("Invalid roll number");
        }
        else{
        this.rollNumber = rollNumber;}
    }
    public char getGrade() {
        return grade;
    }
    public void setGrade(char grade) {
        if(grade<'A' || grade>'F'){
            System.out.println("Invalid grade");
        }
        else{
        this.grade = grade;}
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
