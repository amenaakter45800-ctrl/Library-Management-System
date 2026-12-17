import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id, bookId;
    final String bookTitle, member;
    final LocalDate borrowed = LocalDate.now();
    final LocalDate due = borrowed.plusDays(14);
    LocalDate returned;

    Loan(int id, Book b, String member) {
        this.id = id;
        this.bookId = b.id;
        this.bookTitle = b.title;
        this.member = member;
    }

    String status() {
        if (returned != null) return "Returned";
        return LocalDate.now().isAfter(due) ? "Overdue" : "Borrowed";
    }
}
