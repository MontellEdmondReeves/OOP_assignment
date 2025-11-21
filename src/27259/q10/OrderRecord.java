
public final class OrderRecord extends Invoice {

    public OrderRecord(int id, String createdDate, String updatedDate,
                           String storeName, String storeAddress, String storeEmail,
                           String categoryName, String categoryCode,
                           String productName, String productCode, double price,
                           String customerName, String contactNumber, String address,
                           String orderDate, String orderId,
                           String paymentMethod, String paymentStatus,
                           String shippingAddress, double shippingCost) {
        super(id, createdDate, updatedDate,
              storeName, storeAddress, storeEmail,
              categoryName, categoryCode, productName, productCode, price,
              customerName, contactNumber, address,
              orderDate, orderId,
              paymentMethod, paymentStatus,
              shippingAddress, shippingCost);
    }

    public double calculateTotalAmount() {
        double total = getPrice() + getShippingCost();        
        return total;
    }
}

