public class Book extends Section {
    private String title;
    private String author;
    private String isbn;
    public Book(int id, String createdDate, String updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode, String title, String author, String isbn) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode);
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if(title.isEmpty()){
            System.out.println("Please enter a title");
        }
        else{
        this.title = title;}
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        if(author.isEmpty()){
            System.out.println("Please enter an author");
        }
        else{
        this.author = author;}
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        if(isbn.isEmpty() || isbn.length()<10){
            System.out.println("Please enter a valid ISBN");
        }
        else{
        this.isbn = isbn;}
    }

}
