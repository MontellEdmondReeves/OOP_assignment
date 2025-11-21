public class Section extends Library {
    private String sectionName;
    private String sectionCode;
    public Section(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
        this.sectionName = sectionName;
        this.sectionCode = sectionCode;
    }
    public String getSectionName() {
        return sectionName;
    }
    public void setSectionName(String sectionName) {
        if(sectionName.isEmpty()){
            System.out.println("Please enter a section name");
        }
        else{
        this.sectionName = sectionName;}
    }
    public String getSectionCode() {
        return sectionCode;
    }
    public void setSectionCode(String sectionCode) {
        if(sectionCode.isEmpty() || sectionCode.length()<3){
            System.out.println("Please enter a valid section code");
        }
        else{
        this.sectionCode = sectionCode;}
    }
    

}
