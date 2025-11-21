public class Feedback extends Bill_4 {
    private int rating;
    private String comments;
    public Feedback(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, String serviceName, double serviceCost, String paymentMethod, String paymentDate, double roomCharge, double serviceCharge, double totalBill, int id, String createdDate, String updatedDate, int rating, String comments) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, totalBill, id, createdDate, updatedDate);
        this.rating = rating;
        this.comments = comments;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            System.out.println("Rating must be between 1 and 5.");
        } else {
            this.rating = rating;
        }
    }
    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        if (comments.isEmpty()) {
            System.out.println("Comments cannot be empty.");
        } else {
            this.comments = comments;
        }
    }
    

}
