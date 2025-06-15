package client.controller;

import client.view.HomeView;
import client.model.HomeModel;
import client.view.LoginView;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class HomeController {
    private final HomeView view;
    private final HomeModel model;
    private final String username;
    private final JFrame homeFrame = new JFrame("Home Menu");
    // Constructor to accept stub and initialize the model
    public HomeController(WhatsTheWordInterface stub, String username, Point location) {
        this.view = new HomeView();
        this.model = new HomeModel(stub);
        this.username = username;
        startHomeView(location);
    }

    // Start the HomeView and set up listeners
    public void startHomeView(Point location) {
        homeFrame.setLocation(location);
        // Optional: remove OS window decorations if you want full control
//        homeFrame.getRootPane().setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 4));
        // Register button listeners
        view.addPlayListener(e -> playButtonAction());
        view.addLeaderboardListener(e -> leaderboardButtonAction());
        view.addLogoutListener(e -> logoutButtonAction());

        // Admin-only buttons
        view.addPlayerSettingsListener(e -> playerSettingsAction());
        view.addGameSettingsListener(e -> gameSettingsAction());

        // Check role from server
        try {
            String role = model.getStub().getUserRole(username);
            if ("admin".equalsIgnoreCase(role)) {
                view.setAdminButtonsVisible(true);
            }
        } catch (Exception ex) {
            view.showMessage("Failed to fetch user role.");
        }

        // Finalize and show frame
        homeFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        homeFrame.setContentPane(view);
        homeFrame.pack();

        homeFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logoutButtonAction();
            }
        });

        homeFrame.setVisible(true);
    }


    // Action for Play button
    private void playButtonAction() {
        //dispose current frame
        SwingUtilities.getWindowAncestor(view).dispose();
        //pass stub and username to lobby
        LobbyController lobbyController = new LobbyController(model.getStub(), username, homeFrame.getLocation()); // Pass the stub to HomeController
        lobbyController.startLobbyView(); // Start the HomeView with HomeController
    }

    // Action for Leaderboard button
    private void leaderboardButtonAction() {
        //dispose current frame
        SwingUtilities.getWindowAncestor(view).dispose();
        //pass stub and username to leaderboard
        LeaderboardController leaderboardController = new LeaderboardController(model.getStub(), username, homeFrame.getLocation()); // Pass the stub to HomeController
        leaderboardController.startLeaderboardView(); // Start the HomeView with HomeController
    }

    // Action for Logout button
    private void logoutButtonAction() {
        try {
            model.logout(username); // Inform server of logout
        } catch (Exception ex) {
            view.showMessage("Error during logout.");
        }

        // Close Home window
        SwingUtilities.getWindowAncestor(view).dispose();

        // Re-launch login screen via LoginController (not just the view!)
        new LoginController(model.getStub(), homeFrame.getLocation());
    }

    private void playerSettingsAction() {
        // Close Home window
        SwingUtilities.getWindowAncestor(view).dispose();
        new PlayerSettingsController(model.getStub(), username, homeFrame.getLocation());
    }

    private void gameSettingsAction() {
        SwingUtilities.getWindowAncestor(view).dispose();
        new GameSettingsController(model.getStub(), username, homeFrame.getLocation());
    }

}
