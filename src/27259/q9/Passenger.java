public class Passenger extends Flight{
    private String passengerName;
    private String passportNumber;
    private String nationality;
    public Passenger(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime, String passengerName, String passportNumber, String nationality) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime);
        this.passengerName = passengerName;
        this.passportNumber = passportNumber;}
    public String getPassengerName() {
        return passengerName;}
    public void setPassengerName(String passengerName) {
        if(passengerName.isEmpty()){
            System.out.println("Please enter passenger name");
        }
        else{
        this.passengerName = passengerName;}
    }
    public String getPassportNumber() {
        return passportNumber;}
    public void setPassportNumber(String passportNumber) {
        if(passportNumber.isEmpty()){
            System.out.println("Please enter passport number");
        }
        else{
        this.passportNumber = passportNumber;}
    }
    public String getNationality() {
        return nationality;}
    public void setNationality(String nationality) {
        if(nationality.isEmpty()){
            System.out.println("Please enter nationality");
        }
        else{
        this.nationality = nationality;}
    
}
