package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameSettingsView extends JPanel {
    private final JTextField lobbyTimeField;
    private final JTextField roundTimeField;
    private final JButton saveButton;
    private final JButton backButton;

    public GameSettingsView() {
        setLayout(new BorderLayout(10, 10));
        setPreferredSize(new Dimension(500, 500));

        JLabel titleLabel = new JLabel("Game Settings", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Lobby Wait Time (seconds):"));
        lobbyTimeField = new JTextField();
        formPanel.add(lobbyTimeField);

        formPanel.add(new JLabel("Round Duration (seconds):"));
        roundTimeField = new JTextField();
        formPanel.add(roundTimeField);

        add(formPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        saveButton = new JButton("Save");
        backButton = new JButton("Back");
        bottomPanel.add(saveButton);
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public String getLobbyTime() {
        return lobbyTimeField.getText().trim();
    }

    public String getRoundTime() {
        return roundTimeField.getText().trim();
    }

    public void setLobbyTime(String time) {
        lobbyTimeField.setText(time);
    }

    public void setRoundTime(String time) {
        roundTimeField.setText(time);
    }

    public void addSaveListener(ActionListener listener) {
        saveButton.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        backButton.addActionListener(listener);
    }
}
