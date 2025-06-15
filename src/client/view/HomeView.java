package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomeView extends JPanel {
    private final JButton btnPlay;
    private final JButton btnLeaderboard;
    private final JButton btnLogout;
    private final JButton btnPlayerSettings;
    private final JButton btnGameSettings;
    private final JLabel lblAdminHeader;

    public HomeView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(500, 500));

        // Coffee-inspired background color
        setBackground(new Color(255, 248, 240)); // light cream

        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        Font mainFont = new Font("Montserrat", Font.PLAIN, 18);
        Font titleFont = new Font("Montserrat", Font.BOLD, 26);
        Font headerFont = new Font("Montserrat", Font.BOLD, 20);

        JLabel titleLabel = new JLabel("Welcome to What's The Word!");
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(101, 67, 33)); // dark coffee brown
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        add(titleLabel);

        btnPlay = createStyledButton("▶ Play", mainFont);
        btnLeaderboard = createStyledButton("🏆 Leaderboard", mainFont);
        btnLogout = createStyledButton("⏏ Logout", mainFont);
        btnPlayerSettings = createStyledButton("👥 Player Settings", mainFont);
        btnGameSettings = createStyledButton("⚙ Game Settings", mainFont);

        lblAdminHeader = new JLabel("Admin Panel");
        lblAdminHeader.setFont(headerFont);
        lblAdminHeader.setForeground(new Color(139, 69, 19)); // saddle brown
        lblAdminHeader.setAlignmentX(CENTER_ALIGNMENT);
        lblAdminHeader.setVisible(false);

        add(btnPlay);
        add(Box.createVerticalStrut(10));
        add(btnLeaderboard);
        add(Box.createVerticalStrut(10));
        add(btnLogout);
        add(Box.createVerticalStrut(30));

        add(lblAdminHeader);
        add(Box.createVerticalStrut(10));
        add(btnPlayerSettings);
        add(Box.createVerticalStrut(10));
        add(btnGameSettings);

        btnPlayerSettings.setVisible(false);
        btnGameSettings.setVisible(false);
    }

    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 50));
        button.setFont(font);
        button.setFocusPainted(false);

        // Coffee-themed button colors
        button.setBackground(new Color(210, 180, 140)); // light brown / tan
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border

        return button;
    }

    public void setAdminButtonsVisible(boolean visible) {
        lblAdminHeader.setVisible(visible);
        btnPlayerSettings.setVisible(visible);
        btnGameSettings.setVisible(visible);
    }

    public void addPlayerSettingsListener(ActionListener listener) {
        btnPlayerSettings.addActionListener(listener);
    }

    public void addGameSettingsListener(ActionListener listener) {
        btnGameSettings.addActionListener(listener);
    }

    public void addPlayListener(ActionListener listener) {
        btnPlay.addActionListener(listener);
    }

    public void addLeaderboardListener(ActionListener listener) {
        btnLeaderboard.addActionListener(listener);
    }

    public void addLogoutListener(ActionListener listener) {
        btnLogout.addActionListener(listener);
    }

    public JButton getBtnPlay() {
        return btnPlay;
    }

    public JButton getBtnLeaderboard() {
        return btnLeaderboard;
    }

    public JButton getBtnLogout() {
        return btnLogout;
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
