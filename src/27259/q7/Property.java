public class Property extends Agent {
    private String propertyCode;
    private String propertyType;
    private double price;
    public Property(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber, String propertyCode, String propertyType, double price) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber);
        this.propertyCode = propertyCode;
        this.propertyType = propertyType;
        this.price = price;
    }
    public String getPropertyCode() {
        return propertyCode;
    }
    public void setPropertyCode(String propertyCode) {
        if(propertyCode.isEmpty()){
            System.out.println("Please enter property code");
        }
        else{
        this.propertyCode = propertyCode;}
    }
    public String getPropertyType() {
        return propertyType;
    }
    public void setPropertyType(String propertyType) {
        if(propertyType.isEmpty()){
            System.out.println("Please enter property type");
        }
        else{
        this.propertyType = propertyType;}
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if(price<=0){
            System.out.println("Invalid price");
        }
        else{
        this.price = price;}
    }
    

}
