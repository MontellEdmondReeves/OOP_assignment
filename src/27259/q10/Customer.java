public class Customer extends Product {
    private String customerName;
    private String contactNumber;
    private String customerAddress;

    public Customer(String contactNumber, String customerAddress, String customerName, double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(price, productCode, productName, categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.contactNumber = contactNumber;
        this.customerAddress = customerAddress;
        this.customerName = customerName;
    }




    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank())
            System.out.println("customerName required");
        else{
        this.customerName = customerName;}
    }

    public void setContactNumber(String contactNumber) {
        if (!contactNumber.matches("\\d{10}"))
            System.out.println("contactNumber must be 10 digits");
        else{
        this.contactNumber = contactNumber;}
    }

    public void setCustomerAddress(String customerAddres) {
        if (customerAddres == null || customerAddres.isBlank())
            System.out.println("customerAddres required");
        else{
        this.customerAddress = customerAddres;}
    }

    public String getCustomerName() { return customerName; }
    public String getContactNumber() { return contactNumber; }
    public String getcustomerAddres() { return customerAddress; }
}
