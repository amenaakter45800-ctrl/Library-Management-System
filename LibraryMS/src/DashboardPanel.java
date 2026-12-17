import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel {
    private final Library library;
    private final JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0));
    private final DefaultTableModel recent = UI.model("Member", "Book", "Date", "Status");

    DashboardPanel(Library library) {
        this.library = library;
        setLayout(new BorderLayout());
        JPanel page = UI.page();
        stats.setOpaque(false);
        page.add(stats, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(UI.table(recent));
        scroll.setBorder(BorderFactory.createTitledBorder("Recent Transactions"));
        page.add(scroll);
        add(page);
        refresh();
    }

    void refresh() {
        int copies = 0, available = 0, overdue = 0;
        for (Book b : library.books) {
            copies += b.total;
            available += b.available;
        }
        recent.setRowCount(0);
        for (int i = library.loans.size() - 1; i >= 0; i--) {
            Loan l = library.loans.get(i);
            if (l.status().equals("Overdue")) overdue++;
            recent.addRow(new Object[]{l.member, l.bookTitle, l.borrowed, l.status()});
        }
        stats.removeAll();
        card("Total Copies", copies, UI.BLUE);
        card("Available", available, UI.GREEN);
        card("Borrowed", copies - available, UI.ORANGE);
        card("Overdue", overdue, UI.RED);
        stats.revalidate();
        stats.repaint();
    }

    private void card(String name, int value, Color color) {
        JLabel l = new JLabel("<html><center><font size=7>" + value + "</font><br>" + name + "</center></html>",
                SwingConstants.CENTER);
        l.setOpaque(true);
        l.setBackground(color);
        l.setForeground(Color.WHITE);
        l.setBorder(BorderFactory.createEmptyBorder(16, 8, 16, 8));
        stats.add(l);
    }
}
