package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JPanel {
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JButton btnLogin;
    private final JButton btnFillDemo;
    private final JButton btnBack;

    public LoginView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(500, 500));
        setBackground(new Color(255, 248, 240)); // light cream background
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        Font mainFont = new Font("Montserrat", Font.PLAIN, 18);
        Font titleFont = new Font("Montserrat", Font.BOLD, 26);

        JLabel titleLabel = new JLabel("Login to What's The Word");
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(101, 67, 33)); // dark coffee brown
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        add(titleLabel);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(mainFont);
        lblUsername.setAlignmentX(CENTER_ALIGNMENT);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setMaximumSize(new Dimension(300, 40));
        txtUsername.setFont(mainFont);
        add(txtUsername);
        add(Box.createVerticalStrut(10));

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(mainFont);
        lblPassword.setAlignmentX(CENTER_ALIGNMENT);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setMaximumSize(new Dimension(300, 40));
        txtPassword.setFont(mainFont);
        add(txtPassword);
        add(Box.createVerticalStrut(20));

        btnLogin = createStyledButton("🔐 Login", mainFont);
        btnFillDemo = createStyledButton("✏ Fill Demo Credentials", mainFont);
        btnBack = createStyledButton("↩ Back", mainFont);

        add(btnLogin);
        add(Box.createVerticalStrut(10));
        add(btnFillDemo);
        add(Box.createVerticalStrut(10));
        add(btnBack);
    }

    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 50));
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140)); // light brown / tan
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border
        return button;
    }

    public void addLoginListener(ActionListener listener) {
        btnLogin.addActionListener(listener);
    }

    public void addDemoFillListener(ActionListener listener) {
        btnFillDemo.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }

    public String getUsername() {
        return txtUsername.getText();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void clearFields() {
        txtUsername.setText("");
        txtPassword.setText("");
    }

    public void setUsername(String user) {
        txtUsername.setText(user);
    }

    public void setPassword(String pass) {
        txtPassword.setText(pass);
    }
}
