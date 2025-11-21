public class Baggage extends Ticket {
    private double baggageWeight;
    private double baggageFee;
    public Baggage(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime, String passengerName, String passportNumber, String nationality, String seatNumber, String classType, String ticketNumber, double price, double baggageWeight, double baggageFee) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, classType, ticketNumber, price);
        this.baggageWeight = baggageWeight;}
    public double getBaggageWeight() {
        return baggageWeight;}
    public void setBaggageWeight(double baggageWeight) {
        if(baggageWeight < 0){
            System.out.println("Please enter valid baggage weight");
        }
        else{
        this.baggageWeight = baggageWeight;}}
    public double getBaggageFee() {
        return baggageFee;}
    public void setBaggageFee(double baggageFee) {
        if(baggageFee < 0){
            System.out.println("Please enter valid baggage fee");
        }
        else{
        this.baggageFee = baggageFee;}}

}
