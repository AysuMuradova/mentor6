public class Book {
    private String title, author;
    private int id;
    public static int nextId;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        id=nextId++;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
