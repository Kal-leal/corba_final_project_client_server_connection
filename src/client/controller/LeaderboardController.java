package client.controller;

import client.model.LeaderboardModel;
import client.view.LeaderboardView;
import WhatsTheWord.PlayerEntry;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LeaderboardController {
    private final LeaderboardView view;
    private final LeaderboardModel model;
    private final String username;
    private final JFrame leaderboardFrame = new JFrame("Leaderboard");

    public LeaderboardController(WhatsTheWordInterface stub, String username, Point location) {
        this.view = new LeaderboardView();
        this.model = new LeaderboardModel(stub);
        this.username = username;
        leaderboardFrame.setLocation(location);
    }

    public void startLeaderboardView() {
        // Load the leaderboard and update the view
        loadLeaderboard();

        // Set up action listeners for buttons
        view.addBackListener(e -> returnToHomeMenu());

        // Set up GUI frame for LeaderboardView
        leaderboardFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Override default close
        leaderboardFrame.setContentPane(view);
        leaderboardFrame.pack();
        leaderboardFrame.setVisible(true);

        // Add window listener to handle manual close
        leaderboardFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logoutButtonAction();
            }
        });
    }

    private void loadLeaderboard() {
        PlayerEntry[] topPlayers = model.fetchTopPlayers();
        view.updateLeaderboard(topPlayers);
    }

    private void returnToHomeMenu() {
        //dispose current frame
        SwingUtilities.getWindowAncestor(view).dispose();

        // Create and initialize HomeController, same as how HomeController is initialized from LoginController
        new HomeController(model.getStub(), username, leaderboardFrame.getLocation()); // Pass the stub to HomeController
    }

    private void logoutButtonAction() {
        try {
            model.logout(username); // Inform server of logout
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error during logout.", "Logout Error", JOptionPane.ERROR_MESSAGE);
        }

        // Close Home window
        SwingUtilities.getWindowAncestor(view).dispose();

        // Re-launch login screen via LoginController (not just the view!)
        new LoginController(model.getStub(), leaderboardFrame.getLocation());
    }
}

