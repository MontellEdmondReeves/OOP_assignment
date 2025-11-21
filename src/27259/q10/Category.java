
public class Category extends Store {
    private String categoryName;
    private String categoryCode;

    public Category(String categoryCode, String categoryName, String address, String email, String storeName, int id, String createdDate, String updatedDate) {
        super(address, email, storeName, id, createdDate, updatedDate);
        this.categoryCode = categoryCode;
        this.categoryName = categoryName;
    }


    public void setCategoryName(String categoryName) {
        if (categoryName == null || categoryName.isBlank())
            System.out.println("categoryName required");
        else{
        this.categoryName = categoryName;}
    }

    public void setCategoryCode(String categoryCode) {
        if (categoryCode == null || categoryCode.length() < 3)
            System.out.println("categoryCode must be ≥ 3 chars");
        else{
        this.categoryCode = categoryCode;}
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}
