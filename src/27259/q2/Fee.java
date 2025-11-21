public class Fee extends Result {
    private double tuitionFee;
    private double examFee;
    private double totalFee;
    public Fee(double tuitionFee, double examFee, double totalFee, int obtainedMarks, String remarks, String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, String examDate, int maxMarks) {
        super(obtainedMarks, remarks, address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, examDate, maxMarks);
        this.tuitionFee = tuitionFee;
        this.examFee = examFee;
        this.totalFee = examFee + tuitionFee;
    }
    public double getTuitionFee() {
        return tuitionFee;
    }
    public void setTuitionFee(double tuitionFee) {
        if(tuitionFee<0){
            System.out.println("Invalid tuition fee");
        }
        else{
        this.tuitionFee = tuitionFee;}
    }
    public double getExamFee() {
        return examFee;
    }
    public void setExamFee(double examFee) {
        if(examFee<0){
            System.out.println("Invalid exam fee");
        }
        else{
        this.examFee = examFee;}
    }
    public double getTotalFee() {
        return totalFee;
    }
    public void setTotalFee(double totalFee) {
        if(totalFee<0){
            System.out.println("Invalid total fee");
        }
        else{
        this.totalFee = totalFee;}
    }

}
