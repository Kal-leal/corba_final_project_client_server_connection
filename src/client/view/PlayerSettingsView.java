package client.view;

import WhatsTheWord.UserInformation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
        setBackground(new Color(255, 248, 240)); // light cream background

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(255, 248, 240));

        JLabel titleLabel = new JLabel("Admin Settings", JLabel.CENTER);
        titleLabel.setFont(new Font("Montserrat", Font.BOLD, 22));
        titleLabel.setForeground(new Color(101, 67, 33)); // dark coffee brown
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(255, 248, 240));

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Montserrat", Font.PLAIN, 16));
        searchLabel.setForeground(new Color(101, 67, 33));
        searchPanel.add(searchLabel);

        searchField = new JTextField(20);
        searchField.setFont(new Font("Montserrat", Font.PLAIN, 16));
        searchPanel.add(searchField);

        topPanel.add(searchPanel, BorderLayout.WEST);

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addPanel.setBackground(new Color(255, 248, 240));
        addButton = createStyledButton("Add User");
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
        userTable.setFont(new Font("Montserrat", Font.PLAIN, 14));
        userTable.setForeground(new Color(101, 67, 33));
        userTable.setBackground(new Color(255, 248, 240));
        userTable.getTableHeader().setFont(new Font("Montserrat", Font.BOLD, 14));
        userTable.getTableHeader().setBackground(new Color(210, 180, 140)); // light brown header
        userTable.getTableHeader().setForeground(Color.WHITE);

        // Set custom column widths
        userTable.getColumnModel().getColumn(0).setPreferredWidth(150); // Username
        userTable.getColumnModel().getColumn(2).setPreferredWidth(50);
        userTable.getColumnModel().getColumn(3).setPreferredWidth(50);

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.getViewport().setBackground(new Color(255, 248, 240));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(255, 248, 240));
        backButton = createStyledButton("Back");
        bottomPanel.add(backButton);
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
