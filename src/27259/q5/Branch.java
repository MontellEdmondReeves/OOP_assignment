public class Branch extends Company {
    private String branchName;
    private String locationCode;
    public Branch(String branchName, String locationCode, String companyAddress, String companyName, String phoneNumber, int id, String createdDate, String updatedDate) {
        super(companyAddress, companyName, phoneNumber, id, createdDate, updatedDate);
        this.branchName = branchName;
        this.locationCode = locationCode;
    }
    public String getBranchName() {
        return branchName;
    }
    public String getLocationCode() {
        return locationCode;
    }
    public void setBranchName(String branchName) {
        if(branchName.isEmpty()){
            System.out.println("Branch name cannot be empty.");
        } else{
        this.branchName = branchName;
        }}
    public void setLocationCode(String locationCode) {
        if(locationCode.isEmpty() || locationCode.length()<3){
            System.out.println("Location code is invalid.");
        } else{
        this.locationCode = locationCode;
        }}
        

}
