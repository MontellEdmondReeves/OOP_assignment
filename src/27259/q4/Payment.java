public class Payment extends Service {
    private String paymentMethod;
    private String paymentDate;
    public Payment(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, String serviceName, double serviceCost, String paymentMethod, String paymentDate, int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, id, createdDate, updatedDate);
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod.isEmpty()) {
            System.out.println("Payment method cannot be empty.");
        } else {
            this.paymentMethod = paymentMethod;
        }
    }
    public String getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(String paymentDate) {
        if (paymentDate.isEmpty()) {
            System.out.println("Payment date cannot be empty.");
        } else {
            this.paymentDate = paymentDate;
        }
    }
    

}
