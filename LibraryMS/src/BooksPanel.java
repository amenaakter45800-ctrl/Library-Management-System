import java.awt.*;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;

public class BooksPanel extends JPanel {
    private final Library library;
    private final DefaultTableModel model = UI.model("ID", "Title", "Author", "Category", "Total", "Available");
    private final JTable table = UI.table(model);
    private final JTextField search = new JTextField(24);

    BooksPanel(Library library) {
        this.library = library;
        setLayout(new BorderLayout());
        JPanel page = UI.page();
        page.add(UI.row(new JLabel("Search:"), search, new JLabel("(click a column header to sort)")), BorderLayout.NORTH);
        page.add(new JScrollPane(table));
        page.add(UI.row(
                UI.button("Add", UI.GREEN, () -> form(null)),
                UI.button("Update", UI.BLUE, () -> form(library.find(UI.selectedId(table)))),
                UI.button("Delete", UI.RED, this::delete)), BorderLayout.SOUTH);
        add(page);

        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        refresh();
    }

    @SuppressWarnings("unchecked")
    private void filter() {
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) table.getRowSorter();
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(search.getText().trim()), 1, 2, 3));
    }

    void refresh() {
        model.setRowCount(0);
        for (Book b : library.books) {
            model.addRow(new Object[]{b.id, b.title, b.author, b.category, b.total, b.available});
        }
    }

    private void delete() {
        int id = UI.selectedId(table);
        if (JOptionPane.showConfirmDialog(this, "Delete this book?", "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            library.deleteBook(id);
            refresh();
        }
    }

    /** book == null means add, otherwise update. */
    private void form(Book book) {
        JTextField title = new JTextField(book == null ? "" : book.title, 22);
        JTextField author = new JTextField(book == null ? "" : book.author);
        JTextField category = new JTextField(book == null ? "" : book.category);
        JSpinner copies = new JSpinner(new SpinnerNumberModel(book == null ? 1 : book.total, 0, 10000, 1));
        Object[] fields = {"Title", title, "Author", author, "Category", category, "Copies", copies};
        if (JOptionPane.showConfirmDialog(this, fields, book == null ? "Add Book" : "Update Book",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        String t = title.getText().trim(), a = author.getText().trim(), c = category.getText().trim();
        int n = (Integer) copies.getValue();
        if (book == null) library.addBook(t, a, c, n);
        else library.updateBook(book.id, t, a, c, n);
        refresh();
    }
}
