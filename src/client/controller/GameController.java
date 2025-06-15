package client.controller;

import client.model.GameModel;
import client.view.GameView;
import client.view.ScoreView;
import WhatsTheWord.GameData;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GameController {
    private final JFrame gameFrame = new JFrame("What's The Word");
    private final JPanel cardsPanel = new JPanel(new CardLayout());
    private final GameView gameView = new GameView();
    private final ScoreView scoreView = new ScoreView();

    private final GameModel model;
    private final String username;
    private Timer pollingTimer;

    public GameController(WhatsTheWordInterface stub, String username, Point location) {
        this.model = new GameModel(stub);
        this.username = username;

        setupFrame(location);
        setupListeners();
        startPolling();
    }

    private void setupFrame(Point location) {
        cardsPanel.add(gameView, "round");
        cardsPanel.add(scoreView, "score");

        gameFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        gameFrame.setContentPane(cardsPanel);
        gameFrame.pack();
        gameFrame.setLocation(location);
        gameFrame.setVisible(true);

        gameFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    model.leaveGame(username);  // <-- call leaveGame here
                } catch (Exception ex) {
                    System.err.println("Failed to leave game: " + ex.getMessage());
                }
                logoutAndExit();
            }
        });
    }

    private void setupListeners() {
        gameView.addBackListener(e -> returnToHomeMenu());
        gameView.addGuessListener(e -> {
            String guess = gameView.getGuess();
            if (!guess.isEmpty()) {
                System.out.println("You guessed " + guess);
                model.submitGuess(username, guess); // You should already have this on the model
                gameView.clearGuessInput();
            } else {
                JOptionPane.showMessageDialog(gameView, "Please enter a single valid letter.");
            }
        });
    }

    private void startPolling() {
        pollingTimer = new Timer(1000, e -> {
            try {
                GameData data = model.fetchGameData(username);
                updatePhase(data);
            } catch (Exception ex) {
                System.err.println("Polling failed: " + ex.getMessage());
            }
        });
        pollingTimer.start();
    }

    private void updatePhase(GameData data) {
        CardLayout cl = (CardLayout) cardsPanel.getLayout();

        switch (data.currentPhase) {
            case "round":
                String maskedWord = maskWord(data.currentWord, data.guessedLetters);
                gameView.updateCurrentWord(maskedWord);
                gameView.updateWordLength(data.currentWord.length());

                gameView.updateTimer(data.remainingTime);
                gameView.updateGuesses(data.guessedLetters);
                cl.show(cardsPanel, "round");
                break;
            case "score":
                scoreView.displayScore(data.currentWord, data.guessedLetters, data.winnerUsername, data.remainingTime);
                cl.show(cardsPanel, "score");
                break;
            case "end":
                pollingTimer.stop();
                String message = "Game over!";
                if (data.finalWinnerUsername != null && !data.finalWinnerUsername.isEmpty()) {
                    if(data.finalWinnerUsername.equals("No winner")) {
                        message += "\nToo many players have left the lobby. \nThe game has ended prematurely";
                    } else {
                        message += "\nWinner: " + data.finalWinnerUsername;
                    }
                }
                model.leaveGame(username);
                JOptionPane.showMessageDialog(gameFrame, message);
                returnToHomeMenu();
                break;

            default:
                System.err.println("Unknown phase: " + data.currentPhase);
        }
    }

    // Obscures the word into dashes
    private String maskWord(String word, String guessedLetters) {
        guessedLetters = guessedLetters.toLowerCase();
        StringBuilder masked = new StringBuilder();
        for (char c : word.toLowerCase().toCharArray()) {
            if (guessedLetters.indexOf(c) != -1) {
                masked.append(c);
            } else {
                masked.append("-");
            }
        }
        return masked.toString();
    }

    private void returnToHomeMenu() {
        model.leaveGame(username);
        pollingTimer.stop();
        gameFrame.dispose();
        new HomeController(model.getStub(), username, gameFrame.getLocation());
    }

    private void logoutAndExit() {
        try {
            model.logout(username);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Logout failed.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        gameFrame.dispose();
        new LoginController(model.getStub(), gameFrame.getLocation());
    }
}
