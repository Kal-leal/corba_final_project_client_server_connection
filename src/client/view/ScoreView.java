package client.view;

import javax.swing.*;
import java.awt.*;

public class ScoreView extends JPanel {
    private final JLabel wordLabel = new JLabel();
    private final JLabel guessesLabel = new JLabel();
    private final JLabel winnerLabel = new JLabel();
    private final JLabel timerLabel = new JLabel("Time: 10");

    public ScoreView() {
        setLayout(new GridLayout(4, 1, 10, 10));
        setPreferredSize(new Dimension(500, 500));

        wordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        guessesLabel.setHorizontalAlignment(SwingConstants.CENTER);
        winnerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        wordLabel.setFont(new Font("Arial", Font.BOLD, 22));
        guessesLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        winnerLabel.setFont(new Font("Arial", Font.ITALIC, 20));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));

        add(wordLabel);
        add(guessesLabel);
        add(winnerLabel);
        add(timerLabel);
    }

    public void displayScore(String word, String guesses, String winner, int remainingTime) {
        wordLabel.setText("Word: " + word);
        guessesLabel.setText("Guessed: " + guesses);
        winnerLabel.setText(winner.isEmpty() ? "No winner this round." : "Score Winner: " + winner);
        timerLabel.setText("Time: " + remainingTime);
    }
}
