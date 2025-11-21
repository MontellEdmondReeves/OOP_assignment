public class Bank extends Entity_6 {
    private String bankName;
    private String branchCode;
    private String address;

    public Bank(String address, String bankName, String branchCode, int id, String createdDate, String updatedDate) {
        super(id, createdDate, updatedDate);
        this.address = address;
        this.bankName = bankName;
        this.branchCode = branchCode;
    }
    public String getBankName() {
        return bankName;
    }
    public void setBankName(String bankName) {
        if(bankName.isEmpty()){
            System.out.println("Please enter a bank name");
        }
        else{
        this.bankName = bankName;
        }
    }
    public String getBranchCode() {
        return branchCode;
    }
    public void setBranchCode(String branchCode) {
        if(branchCode.isEmpty() || branchCode.length()<3){
            System.out.println("Invalid Branch Code");
        }
        else{
        this.branchCode = branchCode;
        }
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if(address.isEmpty()){
            System.out.println("Please enter an address");
        }
        else{
        this.address = address;
        }
    }
    


}
