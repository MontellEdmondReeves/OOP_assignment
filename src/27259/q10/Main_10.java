import java.util.Scanner;

public class Main_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // ENTITY
            System.out.print("id: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("createdDate: ");
            String createdDate = sc.nextLine();
            System.out.print("updatedDate: ");
            String updatedDate = sc.nextLine();

            // STORE
            System.out.print("storeName: ");
            String storeName = sc.nextLine();
            System.out.print("storeAddress: ");
            String storeAddress = sc.nextLine();
            System.out.print("storeEmail: ");
            String storeEmail = sc.nextLine();

            // CATEGORY
            System.out.print("categoryName: ");
            String categoryName = sc.nextLine();
            System.out.print("categoryCode: ");
            String categoryCode = sc.nextLine();

            // PRODUCT
            System.out.print("productName: ");
            String productName = sc.nextLine();
            System.out.print("productCode: ");
            String productCode = sc.nextLine();
            System.out.print("price: ");
            double price = Double.parseDouble(sc.nextLine());

            // CUSTOMER
            System.out.print("customerName: ");
            String customerName = sc.nextLine();
            System.out.print("contactNumber (10 digits): ");
            String contactNumber = sc.nextLine();
            System.out.print("customerAddress: ");
            String customerAddress = sc.nextLine();

            // ORDER
            System.out.print("orderDate: ");
            String orderDate = sc.nextLine();
            System.out.print("orderId: ");
            String orderId = sc.nextLine();

            // PAYMENT
            System.out.print("paymentMethod: ");
            String paymentMethod = sc.nextLine();
            System.out.print("paymentStatus: ");
            String paymentStatus = sc.nextLine();

            // SHIPPING
            System.out.print("shippingAddress: ");
            String shippingAddress = sc.nextLine();
            System.out.print("shippingCost: ");
            double shippingCost = Double.parseDouble(sc.nextLine());

            // Create record (raw constructor)
            OrderRecord order = new OrderRecord(
                id, createdDate, updatedDate,
                storeName, storeAddress, storeEmail,
                categoryName, categoryCode,
                productName, productCode, price,
                customerName, contactNumber, customerAddress,
                orderDate, orderId,
                paymentMethod, paymentStatus,
                shippingAddress, shippingCost
            );

            order.setId(id);
            order.setCreatedDate(createdDate);
            order.setUpdatedDate(updatedDate);

            order.setStoreName(storeName);
            order.setAddress(storeAddress);
            order.setEmail(storeEmail);

            order.setCategoryName(categoryName);
            order.setCategoryCode(categoryCode);

            order.setProductName(productName);
            order.setProductCode(productCode);
            order.setPrice(price);

            order.setCustomerName(customerName);
            order.setContactNumber(contactNumber);
            order.setAddress(customerAddress);

            order.setOrderDate(orderDate);
            order.setOrderId(orderId);

            order.setPaymentMethod(paymentMethod);
            order.setPaymentStatus(paymentStatus);

            order.setShippingAddress(shippingAddress);
            order.setShippingCost(shippingCost);

            // FINAL TOTAL
            double totalAmount = order.calculateTotalAmount();

            System.out.println("\n=== ORDER RECORD ===");
            System.out.println("27259: Store: " + order.getStoreName());
            System.out.println("27259: Category: " + order.getCategoryName());
            System.out.println("27259: Product: " + order.getProductName());
            System.out.println("27259: Customer: " + order.getCustomerName());
            System.out.println("27259: Order ID: " + order.getOrderId());
            System.out.println("27259: Payment: " + order.getPaymentMethod() + " (" + order.getPaymentStatus() + ")");
            System.out.println("27259: Shipping to: " + order.getShippingAddress());
            System.out.println("27259: Total Amount: " + totalAmount);

        } catch (Exception ex) {
            System.err.println("ERROR: " + ex.getMessage());
        }

        sc.close();
    }
}
