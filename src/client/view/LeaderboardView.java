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
        String[] columns = {"Rank", "Username", "Games Played", "Wins", "Losses", "Last Played"};

        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells uneditable
            }
        };

        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Widen "Username"
        table.getColumnModel().getColumn(2).setPreferredWidth(150); // Widen "Last Played"
        table.getColumnModel().getColumn(5).setPreferredWidth(200); // Widen "Last Played"

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        btnBack = new JButton("Back");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);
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
