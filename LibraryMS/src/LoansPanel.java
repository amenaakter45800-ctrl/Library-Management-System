import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LoansPanel extends JPanel {
    private final Library library;
    private final DefaultTableModel model = UI.model("Loan ID", "Member", "Book", "Borrowed", "Due", "Status");
    private final JTable table = UI.table(model);
    private final JComboBox<String> bookBox = new JComboBox<>();
    private final JTextField member = new JTextField(14);

    LoansPanel(Library library) {
        this.library = library;
        setLayout(new BorderLayout());
        JPanel page = UI.page();
        page.add(UI.row(new JLabel("Member:"), member, new JLabel("Book:"), bookBox,
                UI.button("Borrow", UI.GREEN, this::borrow)), BorderLayout.NORTH);
        page.add(new JScrollPane(table));
        page.add(UI.row(UI.button("Return Selected", UI.ORANGE, () -> {
            library.giveBack(UI.selectedId(table));
            refresh();
        })), BorderLayout.SOUTH);
        add(page);
        refresh();
    }

    private void borrow() {
        int i = bookBox.getSelectedIndex();
        if (i < 0) throw new IllegalStateException("Add a book first");
        library.borrow(library.books.get(i).id, member.getText().trim());
        member.setText("");
        refresh();
    }

    void refresh() {
        bookBox.removeAllItems();
        for (Book b : library.books) bookBox.addItem(b.id + " - " + b.title + " (" + b.available + " left)");
        model.setRowCount(0);
        for (Loan l : library.loans) {
            model.addRow(new Object[]{l.id, l.member, l.bookTitle, l.borrowed, l.due, l.status()});
        }
    }
}
