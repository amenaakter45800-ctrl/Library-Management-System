import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id;
    String title, author, category;
    int total, available;

    Book(int id, String title, String author, String category, int total) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.total = total;
        this.available = total;
    }
}
