

public class Teacher extends Department_3 {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;
    public Teacher(String address, String departmentCode, String departmentName, String email, String schoolName, String phoneNumber, int id, String createdDate, String updatedDate, String subject, String teacherEmail, String teacherName, String phone) {
        super(address, departmentCode, departmentName, email, schoolName, phoneNumber, id, createdDate, updatedDate);
        this.subject = subject;
        this.teacherEmail = teacherEmail;
        this.teacherName = teacherName;
        this.phone = phone;
    }
    public String getTeacherName() {
        return teacherName;
    }
    public void setTeacherName(String teacherName) {
        if(teacherName.isEmpty()){
            System.out.println("Invalid teacher name");
        }
        else{
        this.teacherName = teacherName;}
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        if(subject.isEmpty()){
            System.out.println("Subject cannot be empty");
        }
        else{
        this.subject = subject;}
    }
    public String getTeacherEmail() {
        return teacherEmail;
    }
    public void setTeacherEmail(String teacherEmail) {
        if(teacherEmail.isEmpty() || !teacherEmail.contains("@")){
            System.out.println("Invalid email");
        }
        else{
        this.teacherEmail = teacherEmail;}
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        if(phone.isEmpty() || phone.length()<10){
            System.out.println("Invalid phone number");
        }
        else{
        this.phone = phone;}
    }
    

}
