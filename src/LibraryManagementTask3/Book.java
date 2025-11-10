package LibraryManagementTask3;

public class Book {
    private int Id;
    private static int nextId;
    private String title;
    private String author;
    private int year;
    private double price;

    public Book(String title, String author, int year, double price) {
        nextId++;
        Id+=nextId;
        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getId() {
        return Id;
    }

    public void getInfo(){
        System.out.println("# "+Id+" | "+title+" | "+" by "+author+" | "+year+" | "+price+" $");
    }
}
