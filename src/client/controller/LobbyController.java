package client.controller;

import client.model.LobbyModel;
import client.view.LobbyView;
import WhatsTheWord.LobbyData;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.List;

public class LobbyController {
    private final LobbyView view;
    private final LobbyModel model;
    private final String username;
    private final JFrame frame = new JFrame("Lobby");
    public LobbyController(WhatsTheWordInterface stub, String username, Point location) {
        this.username = username;
        this.model = new LobbyModel(stub, username);
        this.view = new LobbyView();
        frame.setLocation(location);
    }

    public void startLobbyView() {

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setVisible(true);

        view.addBackListener((ActionEvent e) -> {
            returnToHomeMenu();
        });

        // Add window listener to handle manual close
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logoutButtonAction();
            }
        });
        startLoop();
    }

    private void returnToHomeMenu() {
        //leave lobby
        model.leaveLobby();
        //dispose current frame
        SwingUtilities.getWindowAncestor(view).dispose();

        // Create and initialize HomeController, same as how HomeController is initialized from LoginController
        new HomeController(model.getStub(), username, frame.getLocation()); // Pass the stub to HomeController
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
        new LoginController(model.getStub(), frame.getLocation());
    }

    private void startLoop() {
        new Thread(() -> {
            if (!model.joinLobby()) { //error handling if cannot connect to lobby
                JOptionPane.showMessageDialog(frame, "Failed to join the lobby.", "Error", JOptionPane.ERROR_MESSAGE);
                frame.dispose();
                return;
            }


            /*
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
            Timer loop to check the time left in the lobby
            Check the playres in lobby
            Check if lobby is ready to start
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
             */
            boolean gameReady = false;
            while (!gameReady) {
                LobbyData data = model.getLobbyStatus(); // calls checkLobbyStatus

                int timeLeft = data.timeLeft;
                boolean matchReady = data.matchReady;
                List<String> players = Arrays.asList(data.playersInLobby);

                //Constantly update the player list and time left
                SwingUtilities.invokeLater(() -> {
                    view.updateCountdown(timeLeft);
                    view.updatePlayers(players);
                });

                if (matchReady || timeLeft <= 0) {
                    gameReady = matchReady;  // only enter game if matchReady == true
                    break;
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                    returnToHomeMenu();
                }
            }

            if (gameReady) {
                SwingUtilities.invokeLater(() -> {
                    System.out.println("Match found, now entering game");
                    frame.dispose();
                    new GameController(model.getStub(), username, frame.getLocation());
                });
            } else {
                model.leaveLobby();
                SwingUtilities.invokeLater(() -> {
                    System.out.println("NO MATCH FOUND — RETURN TO HOME");
                    JOptionPane.showMessageDialog(null, "No match found. Please try again.", "Matchmaking Failed", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    new HomeController(model.getStub(), username, frame.getLocation());
                });
            }
        }).start();
    }
}


