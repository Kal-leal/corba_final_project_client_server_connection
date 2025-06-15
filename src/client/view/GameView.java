package client.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


public class GameView extends JPanel {
    private final JLabel currentWordLabel = new JLabel("What's The Word: ");
    private final JLabel timerLabel = new JLabel("Time Left: 30");
    private final JLabel guessedLettersLabel = new JLabel("Guessed Letters: ");
    private final JButton btnBack;
    private final JTextField guessField = new JTextField(2);
    private final JButton guessButton;
    private final JLabel wordLengthLabel = new JLabel("Word Length: ");

    public GameView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(400, 500));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(255, 248, 240)); // light cream background

        Font titleFont = new Font("Montserrat", Font.BOLD, 24);
        Font normalFont = new Font("Montserrat", Font.PLAIN, 20);
        Font smallFont = new Font("Montserrat", Font.PLAIN, 16);

        currentWordLabel.setFont(titleFont);
        currentWordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        currentWordLabel.setForeground(new Color(101, 67, 33)); // dark brown
        add(currentWordLabel);

        add(Box.createVerticalStrut(10));

        timerLabel.setFont(normalFont);
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        timerLabel.setForeground(new Color(101, 67, 33));
        add(timerLabel);

        add(Box.createVerticalStrut(10));

        wordLengthLabel.setFont(smallFont);
        wordLengthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        wordLengthLabel.setForeground(new Color(133, 94, 66));
        add(wordLengthLabel);

        add(Box.createVerticalStrut(10));

        guessedLettersLabel.setFont(normalFont);
        guessedLettersLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        guessedLettersLabel.setForeground(new Color(101, 67, 33));
        add(guessedLettersLabel);

        add(Box.createVerticalStrut(20));

        JPanel guessPanel = new JPanel();
        guessPanel.setLayout(new BoxLayout(guessPanel, BoxLayout.X_AXIS));
        guessPanel.setBackground(new Color(255, 248, 240));

        JLabel guessLabel = new JLabel("Your Guess: ");
        guessLabel.setFont(normalFont);
        guessLabel.setForeground(new Color(101, 67, 33));
        guessPanel.add(guessLabel);

        guessField.setFont(normalFont);
        guessPanel.add(guessField);

        guessPanel.add(Box.createHorizontalStrut(10));

        guessButton = createStyledButton("Guess", normalFont);
        guessPanel.add(guessButton);

        guessPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(guessPanel);

        add(Box.createVerticalStrut(20));

        btnBack = createStyledButton("Back", normalFont);
        btnBack.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(btnBack);

        // Input restrictions: single letter only
        guessField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                String text = guessField.getText();

                if (!Character.isLetter(c)) {
                    e.consume();
                }
                if (text.length() >= 1) {
                    e.consume();
                }
            }
        });
    }

    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 50));
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140)); // light brown / tan
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border
        return button;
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
        return "";
    }

    public void clearGuessInput() {
        guessField.setText("");
    }

    public void addGuessListener(ActionListener listener) {
        guessButton.addActionListener(listener);
        guessField.addActionListener(listener);
    }
}

