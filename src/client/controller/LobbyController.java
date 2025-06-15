package client.controller;

import client.model.LobbyModel;
import client.view.LobbyView;
import WhatsTheWord.LobbyData;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.List;

public class LobbyController {
    private final LobbyView view;
    private final LobbyModel model;
    private final String username;
    private final JFrame frame;
    private Timer pollingTimer;

    public LobbyController(WhatsTheWordInterface stub, String username, Point location) {
        this.username = username;
        this.model = new LobbyModel(stub, username);
        this.view = new LobbyView();

        frame = new JFrame("Lobby");
        frame.setLocation(location);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setVisible(true);

        initListeners();
    }

    public void startLobbyView() {
        if (!model.joinLobby()) {
            showErrorAndReturnHome("Failed to join the lobby.");
            return;
        }
        startPollingLoop();
    }

    private void initListeners() {
        view.addBackListener(e -> returnToHomeMenu());

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logoutAndExit();
            }
        });
    }

    private void startPollingLoop() {
        pollingTimer = new Timer(1000, e -> {
            LobbyData data = model.getLobbyStatus();

            view.updateCountdown(data.timeLeft);
            view.updatePlayers(Arrays.asList(data.playersInLobby));

            if (data.matchReady || data.timeLeft <= 0) {
                pollingTimer.stop();
                handleMatchStatus(data.matchReady);
            }
        });
        pollingTimer.start();
    }

    private void handleMatchStatus(boolean matchReady) {
        closeFrame();

        if (matchReady) {
            System.out.println("Match found, now entering game");
            new GameController(model.getStub(), username, frame.getLocation());
        } else {
            model.leaveLobby();
            showInfo("No match found. Please try again.", "Matchmaking Failed");
            new HomeController(model.getStub(), username, frame.getLocation());
        }
    }

    private void returnToHomeMenu() {
        stopPolling();
        model.leaveLobby();
        closeFrame();
        new HomeController(model.getStub(), username, frame.getLocation());
    }

    private void logoutAndExit() {
        stopPolling();
        try {
            model.logout(username);
        } catch (Exception ex) {
            showError("Error during logout.", "Logout Error");
        }
        closeFrame();
        new LoginController(model.getStub(), frame.getLocation());
    }

    private void stopPolling() {
        if (pollingTimer != null) {
            pollingTimer.stop();
        }
    }

    private void closeFrame() {
        SwingUtilities.getWindowAncestor(view).dispose();
    }

    private void showError(String message, String title) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String message, String title) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    private void showErrorAndReturnHome(String message) {
        showError(message, "Error");
        closeFrame();
        new HomeController(model.getStub(), username, frame.getLocation());
    }
}
