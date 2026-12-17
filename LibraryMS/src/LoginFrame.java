import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    LoginFrame(Library library) {
        super("Library Admin Login");
        JTextField user = new JTextField(16);
        JPasswordField pass = new JPasswordField(16);
        JButton login = UI.button("Login", UI.BLUE, () -> {
            // demo credentials for a class project
            if (user.getText().trim().equals("admin") && new String(pass.getPassword()).equals("admin123")) {
                new MainFrame(library).setVisible(true);
                dispose();
            } else {
                throw new IllegalArgumentException("Wrong username or password");
            }
        });

        JPanel p = new JPanel(new GridLayout(0, 1, 0, 8));
        p.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        JLabel head = new JLabel("Library Management System", SwingConstants.CENTER);
        head.setFont(head.getFont().deriveFont(18f));
        p.add(head);
        p.add(new JLabel("Username"));
        p.add(user);
        p.add(new JLabel("Password"));
        p.add(pass);
        p.add(login);
        add(p);
        getRootPane().setDefaultButton(login);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
