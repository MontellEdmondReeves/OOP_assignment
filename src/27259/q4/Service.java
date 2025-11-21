public class Service extends Booking {
    private String serviceName;
    private double serviceCost;
    public Service(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, String serviceName, double serviceCost, int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, id, createdDate, updatedDate);
        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }
    public String getServiceName() {
        return serviceName;
    }
    public void setServiceName(String serviceName) {
        if (serviceName.isEmpty()) {
            System.out.println("Service name cannot be empty.");
        } else {
            this.serviceName = serviceName;
        }
    }
    public double getServiceCost() {
        return serviceCost;
    }
    public void setServiceCost(double serviceCost) {
        if (serviceCost < 0) {
            System.out.println("Service cost cannot be negative.");
        } else {
            this.serviceCost = serviceCost;
        }
    }
    


}
