
import java.util.Scanner;

public class Main_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("createdDate: ");
        String createdDate = scanner.nextLine();
        System.out.print("updatedDate: ");
        String updatedDate = scanner.nextLine();
        System.out.print("airlineName: ");
        String airlineName = scanner.nextLine();
        System.out.print("address: ");
        String address = scanner.nextLine();
        System.out.print("contactEmail: ");
        String contactEmail = scanner.nextLine();
        System.out.print("flightNumber: ");
        String flightNumber = scanner.nextLine();
        System.out.print("destination: ");
        String destination = scanner.nextLine();
        System.out.print("departureTime: ");
        String departureTime = scanner.nextLine();
        System.out.print("passengerName: ");
        String passengerName = scanner.nextLine();
        System.out.print("passportNumber: ");
        String passportNumber = scanner.nextLine();
        System.out.print("nationality: ");
        String nationality = scanner.nextLine();
        System.out.print("seatNumber: ");
        String seatNumber = scanner.nextLine();
        System.out.print("classType: ");
        String classType = scanner.nextLine();
        System.out.print("ticketNumber: ");
        String ticketNumber = scanner.nextLine();
        System.out.print("price: ");
        double price = scanner.nextDouble();
        System.out.print("baggageWeight: ");
        double baggageWeight = scanner.nextDouble();
        System.out.print("baggageFee: ");
        double baggageFee = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("paymentDate: ");
        String paymentDate = scanner.nextLine();
        System.out.print("paymentMode: ");
        String paymentMode = scanner.nextLine();
        System.out.print("totalFare: ");
        double totalFare = scanner.nextDouble();
        TicketRecord ticketRecord = new TicketRecord(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, classType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode, totalFare);
        ticketRecord.setId(id);
        ticketRecord.setCreatedDate(createdDate);
        ticketRecord.setUpdatedDate(updatedDate);
        ticketRecord.setAirlineName(airlineName);
        ticketRecord.setAddress(address);
        ticketRecord.setContactEmail(contactEmail);
        ticketRecord.setFlightNumber(flightNumber);
        ticketRecord.setDestination(destination);
        ticketRecord.setDepartureTime(departureTime);
        ticketRecord.setPassengerName(passengerName);
        ticketRecord.setPassportNumber(passportNumber);
        ticketRecord.setNationality(nationality);
        ticketRecord.setSeatNumber(seatNumber);
        ticketRecord.setClassType(classType);
        ticketRecord.setTicketNumber(ticketNumber);
        ticketRecord.setPrice(price);
        ticketRecord.setBaggageWeight(baggageWeight);
        ticketRecord.setBaggageFee(baggageFee);
        ticketRecord.setPaymentDate(paymentDate);
        ticketRecord.setPaymentMode(paymentMode);
        ticketRecord.setTotalFare(totalFare);
        System.out.println("27259: Generated Invoice Amount: " + ticketRecord.generateInvoice());
        
    }
}
