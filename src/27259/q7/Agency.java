public class Agency extends Entity_7 {
    private String agencyName;
    private String location;
    private String phoneNumber;
    public Agency(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber) {
        super(id, createdDate, updatedDate);
        this.agencyName = agencyName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }
    public String getAgencyName() {
        return agencyName;
    }
    public void setAgencyName(String agencyName) {
        if(agencyName.isEmpty()){
            System.out.println("Please enter agency name");
        }
        else{
        this.agencyName = agencyName;}
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        if(location.isEmpty()){
            System.out.println("Please enter location");
        }
        else{
        this.location = location;}
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.isEmpty() || phoneNumber.length()<10){
            System.out.println("Please enter a valid phone number");
        }
        else{
        this.phoneNumber = phoneNumber;}
    }
    
}
