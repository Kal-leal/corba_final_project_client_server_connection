package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * This class serves as the Registration user interface
 * wherein new user register their name and password are store in database
 * and will use as their credentials to login in the game
 */
public class RegistrationView extends JPanel{
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JButton btnRegister;
    private final JButton btnBack;
    private final JLabel lblLoading;

    public RegistrationView() {
        // Panel Configuration
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(400, 400));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Font and Colors
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font buttonFont = new Font("Arial", Font.PLAIN, 12);

        // Header
        JLabel header = new JLabel("User Registration", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 18));

        // Labels
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(labelFont);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(labelFont);

        // Text Fields
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        // Loading label (Hidden by default)
        lblLoading = new JLabel("Processing...", JLabel.CENTER);
        lblLoading.setFont(labelFont);
        lblLoading.setVisible(false);

        // Buttons
        btnRegister = new JButton("Register");
        btnBack = new JButton("Back");
        btnRegister.setFont(buttonFont);
        btnBack.setFont(buttonFont);

        // Styling for buttons
        btnRegister.setBackground(new Color(60, 179, 113));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);

        btnBack.setBackground(new Color(220, 20, 60));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);

        // Layout Management
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Header
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(header, gbc);

        // Row 1: Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        gbc.ipadx = 150;
        add(txtUsername, gbc);

        // Row 2: Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        gbc.ipadx = 0;
        add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        gbc.ipadx = 150;
        add(txtPassword, gbc);

        // Row 3: Register Button
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.ipadx = 0;
        add(btnRegister, gbc);

        // Row 4: Back Button
        gbc.gridy = 4;
        add(btnBack, gbc);

        // Row 5: Loading Label
        gbc.gridy = 5;
        add(lblLoading, gbc);

        // Button hover effects
        btnRegister.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnRegister.setBackground(new Color(46, 139, 87));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnRegister.setBackground(new Color(60, 179, 113));
            }
        });

        btnBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(new Color(178, 34, 34));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(new Color(220, 20, 60));
            }
        });
    }

    public void addRegisterListener(ActionListener listener) {
        btnRegister.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }

    public void showLoading(boolean show) {
        lblLoading.setVisible(show);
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
