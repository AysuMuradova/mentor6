import java.util.ArrayList;
import java.util.List;

public class Library {

    private ArrayList<Book>books;

    public Library(ArrayList<Book> books) {
        this.books = books;
    }

    public void addBook(Book book){
        books.add(book);
    }
    public void printAllBooks(){
        for (Book b: books){
            System.out.println(b);
        }
    }

    public void printBooksExtends(List<? extends Book> list) {
        for (Book b : list) {
            System.out.println(b);
        }
        // list.add(new Book("Test", "Author")); //  olmaz
    }

    public void addBooksSuper(List<? super Book> list) {
        list.add(new Book("Animal Farm", "George Orwell"));
        list.add(new Book("The Hobbit", "J.R.R. Tolkien"));
        Object obj = list.get(0); // oxumaq Object tipində mümkündür
    }
}
