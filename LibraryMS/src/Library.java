import java.io.*;
import java.nio.file.*;
import java.util.*;

/** All data and business rules. Saved to library.dat after every change. */
public class Library implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Path FILE = Paths.get("library.dat");

    final List<Book> books = new ArrayList<>();
    final List<Loan> loans = new ArrayList<>();
    private int nextBookId = 1, nextLoanId = 1;

    static Library load() throws IOException, ClassNotFoundException {
        if (Files.exists(FILE)) {
            try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(FILE))) {
                return (Library) in.readObject();
            }
        }
        Library lib = new Library();
        lib.addBook("Java: The Complete Reference", "Herbert Schildt", "Programming", 5);
        lib.addBook("Clean Code", "Robert C. Martin", "Programming", 3);
        lib.addBook("Operating System Concepts", "Silberschatz", "Computer Science", 4);
        lib.addBook("Introduction to Algorithms", "Cormen", "Computer Science", 2);
        return lib;
    }

    private void save() {
        Path tmp = Paths.get("library.tmp");
        try {
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(tmp))) {
                out.writeObject(this);
            }
            Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save data", e);
        }
    }

    Book find(int id) {
        for (Book b : books) if (b.id == id) return b;
        throw new IllegalArgumentException("Book not found");
    }

    private static void check(String title, String author, int total) {
        if (title.isEmpty() || author.isEmpty()) throw new IllegalArgumentException("Title and author are required");
        if (total < 0) throw new IllegalArgumentException("Copies cannot be negative");
    }

    void addBook(String title, String author, String category, int total) {
        check(title, author, total);
        books.add(new Book(nextBookId++, title, author, category, total));
        save();
    }

    void updateBook(int id, String title, String author, String category, int total) {
        check(title, author, total);
        Book b = find(id);
        int out = b.total - b.available;
        if (total < out) throw new IllegalArgumentException(out + " copies are borrowed, total cannot be less");
        b.title = title;
        b.author = author;
        b.category = category;
        b.total = total;
        b.available = total - out;
        save();
    }

    void deleteBook(int id) {
        Book b = find(id);
        if (b.available < b.total) throw new IllegalArgumentException("Return all copies before deleting");
        books.remove(b);
        save();
    }

    void borrow(int bookId, String member) {
        if (member.isEmpty()) throw new IllegalArgumentException("Member name is required");
        Book b = find(bookId);
        if (b.available == 0) throw new IllegalArgumentException("No copy available");
        b.available--;
        loans.add(new Loan(nextLoanId++, b, member));
        save();
    }

    void giveBack(int loanId) {
        for (Loan l : loans) {
            if (l.id == loanId && l.returned == null) {
                l.returned = java.time.LocalDate.now();
                find(l.bookId).available++;
                save();
                return;
            }
        }
        throw new IllegalArgumentException("This book is already returned");
    }
}
