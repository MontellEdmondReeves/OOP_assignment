public class Airline extends Entity_9 {
    private String airlineName;
    private String address;
    private String contactEmail;
    public Airline(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        this.airlineName = airlineName;
        this.address = address;
        this.contactEmail = contactEmail;
    }
    public String getAirlineName() {
        return airlineName;
    }
    public void setAirlineName(String airlineName) {
        if(airlineName.isEmpty()){
            System.out.println("Please enter airline name");
        }
        else{
        this.airlineName = airlineName;}
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if(address.isEmpty()){
            System.out.println("Please enter address");
        }
        else{
        this.address = address;}
    }
    public String getContactEmail() {
        return contactEmail;
    }
    public void setContactEmail(String contactEmail) {
        if(contactEmail.isEmpty() || !contactEmail.contains("@")){
            System.out.println("Please enter contact email");
        }
        else{
        this.contactEmail = contactEmail;}
    }
    

}
