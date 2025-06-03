package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class LobbyView extends JPanel {
    private final JLabel countdownLabel = new JLabel("Waiting for players... ");
    private final JTextArea playerListArea = new JTextArea();
    private final JButton btnBack;

    public LobbyView() {
        setPreferredSize(new Dimension(500, 500));
        setLayout(new BorderLayout());

        countdownLabel.setFont(new Font("Arial", Font.BOLD, 24));
        countdownLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(countdownLabel, BorderLayout.NORTH);

        playerListArea.setEditable(false);
        playerListArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(playerListArea), BorderLayout.CENTER);

        // Create a panel to hold both the status label and back button
        JPanel southPanel = new JPanel(new BorderLayout());

        btnBack = new JButton("Back");
        southPanel.add(btnBack, BorderLayout.EAST); // or WEST if you prefer

        add(southPanel, BorderLayout.SOUTH);
    }

    public void updateCountdown(int seconds) {
        countdownLabel.setText("Waiting for players... " + seconds);
    }


    public void updatePlayers(List<String> players) {
        StringBuilder sb = new StringBuilder();
        sb.append("Players in Lobby:\n");
        for (String player : players) {
            sb.append("- ").append(player).append("\n");
        }
        //update the textarea to have the players in lobby
        playerListArea.setText(sb.toString());
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }
}
