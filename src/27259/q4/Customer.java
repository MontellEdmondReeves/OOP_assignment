public class Customer extends Room {
    private String customerName;
    private String customerEmail;
    private String contactNumber;
    public Customer(String address, String email, String hotelName, String phoneNumber, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String contactNumber, int id, String createdDate, String updatedDate) {
        super(address, email, hotelName, phoneNumber, roomNumber, roomType, pricePerNight, id, createdDate, updatedDate);
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        if (customerName.isEmpty()) {
            System.out.println("Customer name cannot be empty.");
        } else {
            this.customerName = customerName;
        }
    }
    public String getCustomerEmail() {
        return customerEmail;
    }
    public void setCustomerEmail(String customerEmail) {
        if (customerEmail.isEmpty() || !customerEmail.contains("@")) {
            System.out.println("Invalid customer email address.");
        } else {
            this.customerEmail = customerEmail;
        }
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String contactNumber) {
        if (contactNumber.isEmpty() || contactNumber.length() < 10) {
            System.out.println("Contact number must be at least 10 digits.");
        } else {
            this.contactNumber = contactNumber;
        }
    }
    

}
