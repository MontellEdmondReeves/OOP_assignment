public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;
    public Course(String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone, String studentName, int rollNumber, char grade, String contactNumber, String courseName, String courseCode, int creditHours) {
        super(address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate, subject, teacherEmail, teacherName, phone, studentName, rollNumber, grade, contactNumber);
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.creditHours = creditHours;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        if(courseName.isEmpty()){
            System.out.println("Invalid course name");
        }
        else{
        this.courseName = courseName;}
    }
    public String getCourseCode() {
        return courseCode;
    }
    public void setCourseCode(String courseCode) {
        if(courseCode.isEmpty() || courseCode.length()<3){
            System.out.println("Invalid course code");
        }
        else{
        this.courseCode = courseCode;}
    }
    public int getCreditHours() {
        return creditHours;
    }
    public void setCreditHours(int creditHours) {
        if(creditHours<=0){
            System.out.println("Invalid creditHours");
        }
        else{
        this.creditHours = creditHours;}
    }

}
