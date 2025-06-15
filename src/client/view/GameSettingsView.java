package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameSettingsView extends JPanel {
    private final JTextField lobbyTimeField;
    private final JTextField roundTimeField;
    private final JTextField guessLimitField;
    private final JButton saveButton;
    private final JButton backButton;

    public GameSettingsView() {
        setLayout(new BorderLayout(15, 15));
        setPreferredSize(new Dimension(500, 500));
        setBackground(new Color(255, 248, 240)); // light cream background

        JLabel titleLabel = new JLabel("Game Settings", JLabel.CENTER);
        titleLabel.setFont(new Font("Montserrat", Font.BOLD, 24));
        titleLabel.setForeground(new Color(101, 67, 33)); // dark brown
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        formPanel.setBackground(new Color(255, 248, 240));

        Font labelFont = new Font("Montserrat", Font.PLAIN, 18);
        Font fieldFont = new Font("Montserrat", Font.PLAIN, 18);

        JLabel lobbyLabel = new JLabel("Lobby Wait Time (seconds):");
        lobbyLabel.setFont(labelFont);
        lobbyLabel.setForeground(new Color(133, 94, 66));
        formPanel.add(lobbyLabel);

        lobbyTimeField = new JTextField();
        lobbyTimeField.setFont(fieldFont);
        formPanel.add(lobbyTimeField);

        JLabel roundLabel = new JLabel("Round Duration (seconds):");
        roundLabel.setFont(labelFont);
        roundLabel.setForeground(new Color(133, 94, 66));
        formPanel.add(roundLabel);

        roundTimeField = new JTextField();
        roundTimeField.setFont(fieldFont);
        formPanel.add(roundTimeField);

        JLabel guessLimitLabel = new JLabel("Guess Limit (per player):");
        guessLimitLabel.setFont(labelFont);
        guessLimitLabel.setForeground(new Color(133, 94, 66));
        formPanel.add(guessLimitLabel);

        guessLimitField = new JTextField();
        guessLimitField.setFont(fieldFont);
        formPanel.add(guessLimitField);

        add(formPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        bottomPanel.setBackground(new Color(255, 248, 240));

        saveButton = new JButton("Save");
        saveButton.setFont(new Font("Montserrat", Font.BOLD, 18));
        bottomPanel.add(saveButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Montserrat", Font.BOLD, 18));
        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public String getLobbyTime() {
        return lobbyTimeField.getText().trim();
    }

    public String getRoundTime() {
        return roundTimeField.getText().trim();
    }

    public String getGuessLimit() {
        return guessLimitField.getText().trim();
    }

    public void setLobbyTime(String time) {
        lobbyTimeField.setText(time);
    }

    public void setRoundTime(String time) {
        roundTimeField.setText(time);
    }

    public void setGuessLimit(String limit) {
        guessLimitField.setText(limit);
    }

    public void addSaveListener(ActionListener listener) {
        saveButton.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        backButton.addActionListener(listener);
    }
}
