package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class LobbyView extends JPanel {
    private final JLabel countdownLabel = new JLabel("Waiting for players...");
    private final JPanel playerListPanel = new JPanel();
    private final JButton btnBack;

    public LobbyView() {
        setPreferredSize(new Dimension(500, 500));
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(255, 248, 240)); // Light cream

        // Countdown section
        countdownLabel.setFont(new Font("Montserrat", Font.BOLD, 26));
        countdownLabel.setForeground(new Color(101, 67, 33));
        countdownLabel.setHorizontalAlignment(SwingConstants.CENTER);
        countdownLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(countdownLabel, BorderLayout.NORTH);

        // Player list setup
        playerListPanel.setLayout(new BoxLayout(playerListPanel, BoxLayout.Y_AXIS));
        playerListPanel.setBackground(new Color(255, 248, 240)); // Match background
        playerListPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JScrollPane scrollPane = new JScrollPane(playerListPanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(101, 67, 33), 1),
                "Players in Lobby",
                0,
                0,
                new Font("Montserrat", Font.BOLD, 16),
                new Color(101, 67, 33)
        ));
        scrollPane.setBackground(new Color(255, 248, 240));
        scrollPane.getViewport().setBackground(new Color(255, 248, 240));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(255, 248, 240));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnBack = createStyledButton("⬅ Back");
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Montserrat", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true));
        button.setPreferredSize(new Dimension(120, 40));
        return button;
    }

    public void updateCountdown(int seconds) {
        countdownLabel.setText("Waiting for players... " + seconds + "s");
    }

    public void updatePlayers(List<String> players) {
        playerListPanel.removeAll();

        for (String player : players) {
            JLabel playerLabel = new JLabel("• " + player);
            playerLabel.setFont(new Font("Montserrat", Font.PLAIN, 16));
            playerLabel.setForeground(new Color(101, 67, 33));
            playerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            playerListPanel.add(playerLabel);
        }

        playerListPanel.revalidate();
        playerListPanel.repaint();
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }
}
