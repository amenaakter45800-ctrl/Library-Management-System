import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    MainFrame(Library library) {
        super("Library Management System");
        CardLayout cards = new CardLayout();
        JPanel content = new JPanel(cards);
        DashboardPanel dashboard = new DashboardPanel(library);
        BooksPanel books = new BooksPanel(library);
        LoansPanel loans = new LoansPanel(library);
        content.add(dashboard, "Dashboard");
        content.add(books, "Books");
        content.add(loans, "Borrow / Return");

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8));
        menu.setBackground(UI.NAVY);
        menu.add(nav("Dashboard", () -> { dashboard.refresh(); cards.show(content, "Dashboard"); }));
        menu.add(nav("Books", () -> { books.refresh(); cards.show(content, "Books"); }));
        menu.add(nav("Borrow / Return", () -> { loans.refresh(); cards.show(content, "Borrow / Return"); }));
        menu.add(nav("Logout", () -> { new LoginFrame(library).setVisible(true); dispose(); }));

        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(UI.NAVY);
        side.setBorder(BorderFactory.createEmptyBorder(18, 12, 18, 12));
        side.add(menu, BorderLayout.NORTH);

        add(side, BorderLayout.WEST);
        add(content);
        setSize(1000, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private JButton nav(String text, Runnable action) {
        return UI.button(text, UI.NAVY.brighter(), action);
    }
}
