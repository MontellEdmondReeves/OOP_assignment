public class Exam extends Course {
    private String examName;
    private String examDate;
    private int maxMarks;
    public Exam(String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, String examDate, int maxMarks) {
        super(address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours);
        this.examName = examName;
        this.examDate = examDate;
        this.maxMarks = maxMarks;
    }
    public String getExamName() {
        return examName;
    }
    public void setExamName(String examName) {
        if(examName.isEmpty()){
            System.out.println("Invalid exam name");
        }
        else{
        this.examName = examName;}
    }
    public String getExamDate() {
        return examDate;
    }
    public void setExamDate(String examDate) {
        if(examDate.isEmpty()){
            System.out.println("Invalid exam date");
        }
        else{
        this.examDate = examDate;}
    }
    public int getmaxMarks() {
        return maxMarks;
    }
    public void setmaxMarks(int maxMarks) {
        if(maxMarks<=0){
            System.out.println("Invalid total marks");
        }
        else{
        this.maxMarks = maxMarks;}
    }

}
