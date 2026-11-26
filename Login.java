import javax.swing.*;
import java.awt.*;

public class Login {

    public static void showLogin() {
        JFrame frame = new JFrame("Login 🔐");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(18,18,18));

        JLabel title = new JLabel("Welcome Back");
        title.setBounds(120, 30, 200, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField user = new JTextField();
        user.setBounds(100, 90, 200, 35);
        styleField(user);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(100, 140, 200, 35);
        styleField(pass);

        JButton btn = createButton("Login");
        btn.setBounds(130, 200, 140, 40);

        btn.addActionListener(e -> {
            if (UserManager.login(user.getText(), new String(pass.getPassword()))) {
                frame.dispose();
                new UI(user.getText());
            } else {
                JOptionPane.showMessageDialog(frame, "Wrong Credentials ❌");
            }
        });

        frame.add(title);
        frame.add(user);
        frame.add(pass);
        frame.add(btn);

        frame.setVisible(true);
    }

    static void styleField(JTextField f) {
        f.setBackground(new Color(40,40,40));
        f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE);
        f.setFont(new Font("Arial", Font.PLAIN, 14));
    }

    static JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(0,150,255));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);

        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setContentAreaFilled(true);

        return b;
    }
}