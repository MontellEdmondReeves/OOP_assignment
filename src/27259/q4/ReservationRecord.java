public final class ReservationRecord extends Feedback {
    public ReservationRecord(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, String serviceName, double serviceCost, String paymentMethod, String paymentDate, double roomCharge, double serviceCharge, double totalBill, int id, String createdDate, String updatedDate, int rating, String comments) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, totalBill, id, createdDate, updatedDate, rating, comments);
    }
    public double generateBill() {
        return getRoomCharge() + getServiceCharge();
    }
}
