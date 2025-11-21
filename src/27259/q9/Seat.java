public class Seat extends Passenger {
    private String seatNumber;
    private String classType;
    public Seat(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime, String passengerName, String passportNumber, String nationality, String seatNumber, String classType) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality);
        this.seatNumber = seatNumber;
        this.classType = classType;}
    public String getSeatNumber() {
        return seatNumber;}
    public void setSeatNumber(String seatNumber) {
        if(seatNumber.isEmpty()){
            System.out.println("Please enter seat number");
        }
        else{
        this.seatNumber = seatNumber;}}
    public String getClassType() {
        return classType;}
    public void setClassType(String classType) {
        if(classType.isEmpty() || 
           !(classType.equalsIgnoreCase("Economy") || classType.equalsIgnoreCase("Business") || classType.equalsIgnoreCase("First"))){
            System.out.println("Please enter class type");
        }
        else{
        this.classType = classType;}}
        

}
