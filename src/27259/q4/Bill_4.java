public class Bill_4 extends Payment {
    private double roomCharge;
    private double serviceCharge;
    private double totalBill;
    public Bill_4(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, String bookingDate, String checkInDate, String checkOutDate, String serviceName, double serviceCost, String paymentMethod, String paymentDate, double roomCharge, double serviceCharge, double totalBill, int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, id, createdDate, updatedDate);
        this.roomCharge = roomCharge;
        this.serviceCharge = serviceCharge;
        this.totalBill = serviceCharge + roomCharge;
    }
    public double getRoomCharge() {
        return roomCharge;
    }
    public void setRoomCharge(double roomCharge) {
        if (roomCharge < 0) {
            System.out.println("Room charge cannot be negative.");
        } else {
            this.roomCharge = roomCharge;
        }
    }
    public double getServiceCharge() {
        return serviceCharge;
    }
    public void setServiceCharge(double serviceCharge) {
        if (serviceCharge < 0) {
            System.out.println("Service charge cannot be negative.");
        } else {
            this.serviceCharge = serviceCharge;
        }
    }
    public double getTotalBill() {
        return totalBill;
    }
    public void setTotalBill(double totalBill) {
        if (totalBill < 0) {
            System.out.println("Total bill cannot be negative.");
        } else {
            this.totalBill = totalBill;
        }
    }
    

}
