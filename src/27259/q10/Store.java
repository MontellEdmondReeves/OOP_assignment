public class Store extends Entity_10 {
    private String storeName;
    private String address;
    private String email;

    public Store(String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.address = address;
        this.email = email;
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        if(storeName.isEmpty()){
            System.out.println("Store name can not be empty");
        } else{
        this.storeName = storeName;}
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if(address.isEmpty()){
            System.out.println("Address can not be empty");
        } else{
        this.address = address;}

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email.isEmpty() || !email.contains("@")){
            System.out.println("Please enter contact email");
        }else{
        this.email = email;}
    }


}
