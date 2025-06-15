package client.controller;

import client.model.GameSettingsModel;
import client.view.GameSettingsView;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;

public class GameSettingsController {
    private final GameSettingsView view;
    private final GameSettingsModel model;
    private final String username;
    private final JFrame settingsFrame = new JFrame("Game Settings");

    public GameSettingsController(WhatsTheWordInterface stub, String username, Point location) {
        this.view = new GameSettingsView();
        this.model = new GameSettingsModel(stub);
        this.username = username;
        settingsFrame.setLocation(location);
        startGameSettingsView();
    }

    private void startGameSettingsView() {
        int[] durations = model.getGameDurations();
        view.setLobbyTime(String.valueOf(durations[0]));
        view.setRoundTime(String.valueOf(durations[1]));
        view.setGuessLimit(String.valueOf(durations[2]));
        view.addSaveListener(e -> handleSave());
        view.addBackListener(e -> returnToHome());

        settingsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        settingsFrame.setContentPane(view);
        settingsFrame.pack();
        settingsFrame.setVisible(true);
    }

    private void handleSave() {
        try {
            int lobbyTime = Integer.parseInt(view.getLobbyTime());
            int roundTime = Integer.parseInt(view.getRoundTime());
            int guessLimit = Integer.parseInt(view.getGuessLimit());
            boolean success = model.updateGameSettings(lobbyTime, roundTime, guessLimit);
            if (success) {
                JOptionPane.showMessageDialog(view, "Settings updated successfully.");
            } else {
                JOptionPane.showMessageDialog(view, "Failed to update settings.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Please enter valid integers for times.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void returnToHome() {
        settingsFrame.dispose();
        new HomeController(model.getStub(), username, settingsFrame.getLocation());
    }
}
