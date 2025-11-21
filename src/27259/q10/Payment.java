
public class Payment extends Order {
    private String paymentMethod;
    private String paymentStatus;

    public Payment(String paymentMethod, String paymentStatus, String orderDate, String orderId, String contactNumber, String customerAddress, String customerName, double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(orderDate, orderId, contactNumber, customerAddress, customerName, price, productCode, productName, categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }


    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.isBlank())
            System.out.println("paymentMethod required");
        else{
        this.paymentMethod = paymentMethod;}
    }

    public void setPaymentStatus(String paymentStatus) {
        if (paymentStatus == null || paymentStatus.isBlank())
            System.out.println("paymentStatus required");
        else{
        this.paymentStatus = paymentStatus;}
    }

    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
}
