public class Product extends Category {
    private String productName;
    private String productCode;
    private double price;

    public Product(double price, String productCode, String productName, String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(categoryCode, categoryName, address, email, storeName, id, createdDate, updatedDate);
        this.price = price;
        this.productCode = productCode;
        this.productName = productName;
    }



    public void setProductName(String productName) {
        if (productName == null || productName.isBlank())
            System.out.println("productName required");
        else{
        this.productName = productName;}
    }

    public void setProductCode(String productCode) {
        if (productCode == null || productCode.isBlank())
            System.out.println("productCode required");
        else{
        this.productCode = productCode;}
    }

    public void setPrice(double price) {
        if (price <= 0) System.out.println("price must be > 0");
        else{
        this.price = price;}
    }

    public String getProductName() { return productName; }
    public String getProductCode() { return productCode; }
    public double getPrice() { return price; }
}
