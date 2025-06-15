package client.view;

import WhatsTheWord.PlayerEntry;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class LeaderboardView extends JPanel {
    private final JTable table;
    private final JButton btnBack;

    public LeaderboardView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(500, 500));
        setBackground(new Color(255, 248, 240)); // light cream background

        String[] columns = {"Rank", "Username", "Games", "Wins", "Losses", "Last Played"};

        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells uneditable
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Montserrat", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Montserrat", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(210, 180, 140)); // light brown header
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(210, 180, 140)); // grid lines light brown

        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Widen "Username"
        table.getColumnModel().getColumn(5).setPreferredWidth(200); // Widen "Last Played"

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(255, 248, 240)); // match panel background
        add(scrollPane, BorderLayout.CENTER);

        btnBack = createStyledButton("⬅ Back");

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(255, 248, 240)); // match background
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Montserrat", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140)); // light brown
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border
        button.setPreferredSize(new Dimension(120, 40));
        return button;
    }

    public void updateLeaderboard(PlayerEntry[] stats) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (int i = 0; i < stats.length; i++) {
            PlayerEntry p = stats[i];
            model.addRow(new Object[]{
                    (i + 1),
                    p.username,
                    p.games_played,
                    p.wins,
                    p.losses,
                    p.last_played
            });
        }
    }

    public void addBackListener(ActionListener listener) {
        btnBack.addActionListener(listener);
    }
}

