import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginUI extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton;

    public LoginUI() {
        setTitle("Online Exam System - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        loginButton = new JButton("Login");
        panel.add(new JLabel());
        panel.add(loginButton);

        add(panel);

        // ✅ UPDATED PART (opens dashboard)
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                boolean result = LoginService.login(email, password);

                if (result) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    new DashboardUI().setVisible(true); // open dashboard
                    dispose(); // close login window
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials!");
                }
            }
        });
    }

    public static void main(String[] args) {
        new LoginUI().setVisible(true);
    }
}