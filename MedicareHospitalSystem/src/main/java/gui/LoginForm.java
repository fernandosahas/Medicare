package gui;

import model.Administrator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm() {
        setTitle("Login Form");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField(); panel.add(txtUsername);
        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField(); panel.add(txtPassword);

        btnLogin = new JButton("Login"); panel.add(btnLogin);

        getContentPane().add(panel);

        btnLogin.addActionListener(e -> {
            Administrator admin = new Administrator("A001", "Full");
            if (admin.login(txtUsername.getText(), new String(txtPassword.getPassword()))) {
                JOptionPane.showMessageDialog(null, "Login Successful!");
                dispose();
                new MainMenuForm().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Credentials!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
