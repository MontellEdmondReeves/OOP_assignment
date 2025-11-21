public class Library  extends Entity_8{
    private String libraryName;
    private String location;
    private String phoneNumber;
    public Library(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber) {
        super(id, createdDate, updatedDate);
        this.libraryName = libraryName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }
    public String getLibraryName() {
        return libraryName;
    }
    public void setLibraryName(String libraryName) {
        if(libraryName.isEmpty()){
            System.out.println("Please enter a library name");
        }
        else{
        this.libraryName = libraryName;}
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        if(location.isEmpty()){
            System.out.println("Please enter a location");
        }
        else{
        this.location = location;}
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.isEmpty() || phoneNumber.length()!=10){
            System.out.println("Please enter a valid phone number");
        }
        else{
        this.phoneNumber = phoneNumber;}
    }

}
