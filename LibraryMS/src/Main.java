import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                new LoginFrame(Library.load()).setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Startup failed: " + e.getMessage());
            }
        });
    }
}
