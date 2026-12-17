import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

/** Shared styling and table helpers. */
class UI {
    static final Color NAVY = new Color(30, 50, 110), BG = new Color(244, 246, 250),
            BLUE = new Color(45, 110, 235), GREEN = new Color(20, 165, 110),
            ORANGE = new Color(240, 140, 30), RED = new Color(220, 60, 60);

    static JButton button(String text, Color color, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        b.addActionListener(e -> {
            try {
                action.run();
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(b, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        return b;
    }

    static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
            public Class<?> getColumnClass(int c) {
                // numbers must sort as numbers, not as text
                return getRowCount() > 0 ? getValueAt(0, c).getClass() : Object.class;
            }
        };
    }

    static JTable table(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setRowHeight(28);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setRowSorter(new TableRowSorter<>(m));
        t.getTableHeader().setReorderingAllowed(false);
        return t;
    }

    static int selectedId(JTable t) {
        int row = t.getSelectedRow();
        if (row < 0) throw new IllegalStateException("Select a row first");
        return (Integer) t.getModel().getValueAt(t.convertRowIndexToModel(row), 0);
    }

    static JPanel row(Component... items) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        p.setOpaque(false);
        for (Component c : items) p.add(c);
        return p;
    }

    static JPanel page() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        return p;
    }
}
