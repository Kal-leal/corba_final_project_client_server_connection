package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


public class GameView extends JPanel {
    private final JLabel currentWordLabel = new JLabel("What's The Word: ");
    private final JLabel timerLabel = new JLabel("Time Left: 30");
    private final JLabel guessedLettersLabel = new JLabel("Guessed Letters: ");
    private final JButton btnBack;
    private final JTextField guessField = new JTextField(1); // 1-character wide input
    private final JButton guessButton = new JButton("Guess");
    private final JLabel wordLengthLabel = new JLabel("Word Length: ");

    public GameView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(500, 500));

        // Word display at the top
        currentWordLabel.setFont(new Font("Arial", Font.BOLD, 24));
        currentWordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(currentWordLabel, BorderLayout.NORTH);

        // Center panel for timer and guessed letters
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 1, 10, 10));

        timerLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(timerLabel);

        wordLengthLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        wordLengthLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(wordLengthLabel);

        guessedLettersLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        guessedLettersLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(guessedLettersLabel);

        // Panel for guess input
        JPanel guessPanel = new JPanel();
        guessPanel.setLayout(new FlowLayout());
        guessField.setFont(new Font("Arial", Font.PLAIN, 18));
        guessField.setColumns(2);
        guessPanel.add(new JLabel("Your Guess: "));
        guessPanel.add(guessField);
        guessPanel.add(guessButton);
        centerPanel.add(guessPanel);

        add(centerPanel, BorderLayout.CENTER);

        // Back button at the bottom
        btnBack = new JButton("Back");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void updateWordLength(int length) {
        wordLengthLabel.setText("Word Length: " + length);
    }

    public void updateCurrentWord(String currentWord) {
        currentWordLabel.setText("What's The Word: " + currentWord);
    }

    public void updateTimer(long secondsRemaining) {
        timerLabel.setText("Time Left: " + secondsRemaining);
    }

    public void updateGuesses(String guessedLetters) {
        guessedLettersLabel.setText("Guessed Letters: " + guessedLetters);
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }

    public String getGuess() {
        String text = guessField.getText().trim();
        if (text.length() == 1 && Character.isLetter(text.charAt(0))) {
            return text;
        }
        return ""; // Invalid input
    }


    public void clearGuessInput() {
        guessField.setText("");
    }

    public void addGuessListener(ActionListener listener) {
        guessButton.addActionListener(listener);
        guessField.addActionListener(listener);
    }
}
