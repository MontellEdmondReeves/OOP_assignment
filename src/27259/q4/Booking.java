public class Booking extends Customer {
    private String bookingDate;
    private String checkInDate;
    private String checkOutDate;
    public Booking(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, id, createdDate, updatedDate);
        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }
    public String getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(String bookingDate) {
        if (bookingDate.isEmpty()) {
            System.out.println("Booking date cannot be empty.");
        } else {
            this.bookingDate = bookingDate;
        }
    }
    public String getCheckInDate() {
        return checkInDate;
    }
    public void setCheckInDate(String checkInDate) {
        if (checkInDate.isEmpty()) {
            System.out.println("Check-in date cannot be empty.");
        } else {
            this.checkInDate = checkInDate;
        }
    }
    public String getCheckOutDate() {
        return checkOutDate;
    }
    public void setCheckOutDate(String checkOutDate) {
        if (checkOutDate.isEmpty()) {
            System.out.println("Check-out date cannot be empty.");
        } else {
            this.checkOutDate = checkOutDate;
        }
    }
    

}
