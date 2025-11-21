public class Room extends Hotel{
    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    public Room(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight,  int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, id, createdDate, updatedDate);
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        if (roomNumber <= 0) {
            System.out.println("Room number must be positive.");
        } else {
            this.roomNumber = roomNumber;
        }
    }
    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        if (roomType.isEmpty()) {
            System.out.println("Room type cannot be empty.");
        } else {
            this.roomType = roomType;
        }
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight < 0) {
            System.out.println("Price per night cannot be negative.");
        } else {
            this.pricePerNight = pricePerNight;
        }
    }
    

}
