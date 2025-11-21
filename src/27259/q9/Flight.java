public class Flight extends Airline {
    private String flightNumber;
    private String destination;
    private String departureTime;
    public Flight(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail);
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        if(flightNumber.isEmpty()){
            System.out.println("Please enter flight number");
        }
        else{
        this.flightNumber = flightNumber;}
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        if(destination.isEmpty()){
            System.out.println("Please enter destination");
        }
        else{
        this.destination = destination;}
    }
    public String getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(String departureTime) {
        if(departureTime.isEmpty()){
            System.out.println("Please enter departure time");
        }
        else{
        this.departureTime = departureTime;}
    }
    
    
}
