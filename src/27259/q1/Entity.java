
    public class Entity{
    private int id;
    private String createdDate;
    private String updatedDate;


    public Entity(int id, String createdDate, String updatedDate) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id<=0){
            System.out.println("Invalid ID");
        }
        else{
        this.id = id;
        }
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        if(createdDate.isEmpty()){
            System.out.println("Please enter a date");
        }
        else{
        this.createdDate = createdDate;
        }
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        if(updatedDate.isEmpty()){
            System.out.println("Please enter a date");
        }
        else{
        this.updatedDate = updatedDate;
        }
    }
    
}

