
public class Order extends Customer {
    private String orderDate;
    private String orderId;

    public Order(String orderDate, String orderId, String contactNumber, String customerAddress, String customerName, double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(contactNumber, customerAddress, customerName, price, productCode, productName, categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.orderDate = orderDate;
        this.orderId = orderId;
    }


    public void setOrderDate(String orderDate) {
        if (orderDate == null || orderDate.isBlank())
            System.out.println("orderDate required");
        else{
        this.orderDate = orderDate;}
    }

    public void setOrderId(String orderId) {
        if (orderId == null || orderId.isBlank())
            System.out.println("orderId required");
        else{
        this.orderId = orderId;}
    }

    public String getOrderDate() { return orderDate; }
    public String getOrderId() { return orderId; }
}
