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
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(500, 500));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel lblUsername = new JLabel("Username:");
        JLabel lblPassword = new JLabel("Password:");

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        btnLogin = new JButton("Login");
        btnFillDemo = new JButton("Fill Demo Credentials");
        btnBack = new JButton("Back");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Row 0: Username Label & Field
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.ipadx = 1;
        add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.ipadx = 100;
        add(txtUsername, gbc);

        // Row 1: Password Label & Field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.ipadx = 1;
        add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.ipadx = 100;
        add(txtPassword, gbc);

        // Row 2: Login Button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(btnLogin, gbc);

        // Row 3: Fill Demo Button
        gbc.gridy = 3;
        add(btnFillDemo, gbc);

        // Row 4: Back Button
        gbc.gridy = 4;
        add(btnBack, gbc);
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