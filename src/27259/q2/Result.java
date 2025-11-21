public class Result extends Exam {
    private int obtainedMarks;
    private String remarks;

    public Result(int obtainedMarks, String remarks, String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, String examDate, int maxMarks) {
        super(address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, examDate, maxMarks);
        this.obtainedMarks = obtainedMarks;
        this.remarks = remarks;
    }
    public int getObtainedMarks() {
        return obtainedMarks;
    }
    public void setObtainedMarks(int obtainedMarks) {
        if(obtainedMarks<0){
            System.out.println("Invalid obtained marks");
        }
        else{
        this.obtainedMarks = obtainedMarks;}
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        if(remarks.isEmpty()){
            System.out.println("Remarks cannot be empty");
        }
        else{
        this.remarks = remarks;}
    }
    



}
