public class Invoice_10 extends Shipping {
    private double totalAmount;

    public Invoice_10(double totalAmount, String shippingAddress, double shippingCost, String paymentMethod, String paymentStatus, String orderDate, String orderId, String contactNumber, String customerAddress, String customerName, double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(shippingAddress, shippingCost, paymentMethod, paymentStatus, orderDate, orderId, contactNumber, customerAddress, customerName, price, productCode, productName, categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.totalAmount = totalAmount;
    }



    public void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0)
            System.out.println("totalAmount must be > 0");
        else{
        this.totalAmount = totalAmount;}
    }

    public double getTotalAmount() { return totalAmount; }
}
