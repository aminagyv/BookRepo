public class Book {
    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private String bookName;
    private int id;


    public Book(){}

    public void bookInfo(){
        System.out.println("Book Name: "+bookName);
        System.out.println("Id: "+id);
    }
    




}
