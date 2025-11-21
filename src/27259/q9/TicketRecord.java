public fianl class TicketRecord extends Invoice {
    public TicketRecord(int id, String createdDate, String updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, String departureTime, String passengerName, String passportNumber, String nationality, String seatNumber, String classType, String ticketNumber, double price, double baggageWeight, double baggageFee, String paymentDate, String paymentMode, double totalFare) {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, classType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode, totalFare); }
    public double generateInvoice() {
        return getPrice() + getBaggageFee(); }

}
