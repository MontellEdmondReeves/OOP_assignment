public class Agent extends Agency {
    private String agentName;
    private String email;
    private String licenseNumber;
    public Agent(int id, String createdDate, String updatedDate, String agencyName, String location, String phoneNumber, String agentName, String email, String licenseNumber) {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber);
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }
    public String getAgentName() {
        return agentName;
    }
    public void setAgentName(String agentName) {
        if(agentName.isEmpty()){
            System.out.println("Please enter agent name");
        }
        else{
        this.agentName = agentName;}
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if(email.isEmpty() || !email.contains("@")){
            System.out.println("Please enter a valid email");
        }
        else{
        this.email = email;}
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        if(licenseNumber.isEmpty()){
            System.out.println("Please enter license number");
        }
        else{
        this.licenseNumber = licenseNumber;}
    }
    

}
