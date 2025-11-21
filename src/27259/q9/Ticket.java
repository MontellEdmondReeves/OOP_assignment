public class Ticket extends Seat {
    private String ticketNumber;
    private double price;
    public Ticket(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime, String passengerName, String passportNumber, String nationality, String seatNumber, String classType, String ticketNumber, double price) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, classType);
        this.ticketNumber = ticketNumber;
        this.price = price;}
    public String getTicketNumber() {
        return ticketNumber;}
    public void setTicketNumber(String ticketNumber) {
        if(ticketNumber.isEmpty()){
            System.out.println("Please enter ticket number");
        }
        else{
        this.ticketNumber = ticketNumber;}}
    public double getPrice() {
        return price;}
    public void setPrice(double price) {
        if(price < 0){
            System.out.println("Please enter valid price");
        }
        else{
        this.price = price;}}

}
