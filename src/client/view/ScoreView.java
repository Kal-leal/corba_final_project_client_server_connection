package client.view;

import javax.swing.*;
import java.awt.*;

public class ScoreView extends JPanel {
    private final JLabel wordLabel = new JLabel();
    private final JLabel guessesLabel = new JLabel();
    private final JLabel winnerLabel = new JLabel();
    private final JLabel timerLabel = new JLabel("Time: 10");

    public ScoreView() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(new Color(255, 248, 240));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40)); // outer padding

        add(Box.createVerticalGlue());

        add(createCardLabel(wordLabel, new Font("Montserrat", Font.BOLD, 24)));
        add(Box.createVerticalStrut(15));
        add(createCardLabel(guessesLabel, new Font("Montserrat", Font.PLAIN, 20)));
        add(Box.createVerticalStrut(15));
        add(createCardLabel(winnerLabel, new Font("Montserrat", Font.ITALIC, 20)));
        add(Box.createVerticalStrut(25));
        add(createTimerCard(timerLabel));

        add(Box.createVerticalGlue());
    }

    private JPanel createCardLabel(JLabel label, Font font) {
        label.setFont(font);
        label.setForeground(new Color(101, 67, 33));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 240, 220));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 180, 140), 2, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        panel.add(label, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        return panel;
    }

    private JPanel createTimerCard(JLabel label) {
        label.setFont(new Font("Montserrat", Font.BOLD, 24));
        label.setForeground(new Color(255, 255, 255));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(101, 67, 33)); // dark coffee brown
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 180, 140), 2, true),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        panel.add(label, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        return panel;
    }

    public void displayScore(String word, String guesses, String winner, int remainingTime) {
        wordLabel.setText("🟫 Word: " + word);
        guessesLabel.setText("📝 Guessed: " + guesses);
        winnerLabel.setText(winner.isEmpty() ? "😐 No winner this round." : "🏆 Score Winner: " + winner);
        timerLabel.setText("⏳ Time: " + remainingTime + "s");
    }
}
