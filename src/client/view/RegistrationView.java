package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegistrationView extends JPanel {
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JButton btnRegister;
    private final JButton btnBack;

    public RegistrationView() {
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(500, 500));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        setBackground(new Color(255, 248, 240)); // light cream background

        JLabel lblUsername = new JLabel("Username:");
        JLabel lblPassword = new JLabel("Password:");

        lblUsername.setFont(new Font("Montserrat", Font.PLAIN, 16));
        lblUsername.setForeground(new Color(101, 67, 33)); // dark coffee brown
        lblPassword.setFont(new Font("Montserrat", Font.PLAIN, 16));
        lblPassword.setForeground(new Color(101, 67, 33));

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Montserrat", Font.PLAIN, 16));
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Montserrat", Font.PLAIN, 16));

        btnRegister = createStyledButton("Register");
        btnBack = createStyledButton("Back");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.ipadx = 100;
        add(txtUsername, gbc);

        // Row 1: Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.ipadx = 1;
        add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.ipadx = 100;
        add(txtPassword, gbc);

        // Row 2: Register Button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(btnRegister, gbc);

        // Row 3: Back Button
        gbc.gridy = 3;
        add(btnBack, gbc);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Montserrat", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140)); // light brown
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border
        button.setPreferredSize(new Dimension(140, 40));
        return button;
    }

    public void addRegisterListener(ActionListener listener) {
        btnRegister.addActionListener(listener);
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
