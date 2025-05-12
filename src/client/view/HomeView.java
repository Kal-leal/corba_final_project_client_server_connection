package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomeView extends JPanel {
    private final JButton btnPlay;
    private final JButton btnLeaderboard;
    private final JButton btnLogout;

    public HomeView() {
        // Set up layout and panel properties
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(500, 500));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        // Initialize buttons
        btnPlay = new JButton("Play");
        btnLeaderboard = new JButton("Leaderboard");
        btnLogout = new JButton("Logout");

        // Set up gridbag constraints for centering
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Row 0: Play Button
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(btnPlay, gbc);

        // Row 1: Leaderboard Button
        gbc.gridy = 1;
        add(btnLeaderboard, gbc);

        // Row 2: Logout Button
        gbc.gridy = 2;
        add(btnLogout, gbc);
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