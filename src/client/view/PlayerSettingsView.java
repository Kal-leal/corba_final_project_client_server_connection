package client.view;

import WhatsTheWord.UserInformation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionListener;

public class PlayerSettingsView extends JPanel {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton;
    private JButton backButton;

    public PlayerSettingsView() {
        setLayout(new BorderLayout(10, 10));
        setPreferredSize(new Dimension(500, 500));
        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel("Admin Settings", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.RED);
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel searchLabel = new JLabel("Search:");
        searchField = new JTextField(20);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        topPanel.add(searchPanel, BorderLayout.WEST);

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addButton = new JButton("Add User");
        addPanel.add(addButton);
        topPanel.add(addPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table and Scroll Pane
        String[] columnNames = {"Username", "Password", "Role", "Status", "Update", "Delete"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4 || column == 5; // Update/Delete buttons only
            }
        };

        userTable = new JTable(tableModel);
        userTable.setRowHeight(30);

        // Set custom column widths
        userTable.getColumnModel().getColumn(0).setPreferredWidth(150); // Username
        userTable.getColumnModel().getColumn(2).setPreferredWidth(50);
        userTable.getColumnModel().getColumn(3).setPreferredWidth(50);

        // Add scroll pane
        JScrollPane scrollPane = new JScrollPane(userTable);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        backButton = new JButton("Back");
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void updateTable(UserInformation[] users) {
        tableModel.setRowCount(0); // Clear old data

        for (UserInformation user : users) {
            tableModel.addRow(new Object[]{
                    user.username,
                    user.password,
                    user.role,
                    user.status,
                    "Update",
                    "Delete"
            });
        }
    }

    public JTable getUserTable() {
        return userTable;
    }

    public String getSearchText() {
        return searchField.getText().trim();
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public void addBackListener(ActionListener listener) {
        backButton.addActionListener(listener);
    }

    public void addAddUserListener(ActionListener listener) {
        addButton.addActionListener(listener);
    }
}
