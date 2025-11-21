public class Shipping extends Payment {
    private String shippingAddress;
    private double shippingCost;

    public Shipping(String shippingAddress, double shippingCost, String paymentMethod, String paymentStatus, String orderDate, String orderId, String contactNumber, String customerAddress, String customerName, double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(paymentMethod, paymentStatus, orderDate, orderId, contactNumber, customerAddress, customerName, price, productCode, productName, categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.shippingAddress = shippingAddress;
        this.shippingCost = shippingCost;
    }



    public void setShippingAddress(String shippingAddress) {
        if (shippingAddress == null || shippingAddress.isBlank())
           System.out.println("shippingAddress required");
        else{
        this.shippingAddress = shippingAddress;}
    }

    public void setShippingCost(double shippingCost) {
        if (shippingCost < 0)
           System.out.println("shippingCost must be ≥ 0");
        else{
        this.shippingCost = shippingCost;}
    }

    public String getShippingAddress() { return shippingAddress; }
    public double getShippingCost() { return shippingCost; }
}
