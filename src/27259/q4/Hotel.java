public class Hotel extends Entity_4 {
    private String hotelName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hotel(String address, String email, String hotelName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.address = address;
        this.email = email;
        this.hotelName = hotelName;
        this.phoneNumber = phoneNumber;
    }

    public String getHotelName() {
        return hotelName;
    }
    public void setHotelName(String hotelName) {
        if(hotelName.isEmpty()){
            System.out.println("Hotel name cannot be empty.");
        }
        else{
        this.hotelName = hotelName;}
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if(address.isEmpty()){
            System.out.println("Address cannot be empty.");
        }
        else{
        this.address = address;}
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.isEmpty() || phoneNumber.length()<10){
            System.out.println("Phone number must be at least 10 digits.");
        }
        else{
        this.phoneNumber = phoneNumber;}
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if(email.isEmpty() || !email.contains("@")){
            System.out.println("Invalid email address.");
        }
        else{
        this.email = email;}
    }
    

}
