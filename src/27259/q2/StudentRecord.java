public final class StudentRecord extends Fee {
    private double averageMarks;
    public StudentRecord(double averageMarks, double tuitionFee, double examFee, double totalFee, int obtainedMarks, String remarks, String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber, String courseName, String courseCode, int creditHours, String examName, String examDate, int maxMarks) {
        super(tuitionFee, examFee, totalFee, obtainedMarks, remarks, address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, examDate, maxMarks);
        this.averageMarks = averageMarks;
    }
    public double calculateAverageMarks(){
        double average = (double)getObtainedMarks() / getmaxMarks() * 100;
        this.averageMarks = average;
        return average;
    }


}
