package client.controller;

import client.model.PlayerSettingsModel;
import client.view.PlayerSettingsView;
import WhatsTheWord.UserInformation;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.IntConsumer;

public class PlayerSettingsController {
    private final PlayerSettingsView view;
    private final PlayerSettingsModel model;
    private final String username;
    private final JFrame userFrame = new JFrame("Player Settings");

    public PlayerSettingsController(WhatsTheWordInterface stub, String username, Point location) {
        this.view = new PlayerSettingsView();
        this.model = new PlayerSettingsModel(stub);
        this.username = username;
        userFrame.setLocation(location);
        startPlayerSettingsView();
    }

    public void startPlayerSettingsView() {
        loadUserTable(model.fetchAllUsers());

        // Activate action listeners
        view.addBackListener(e -> returnToHomeMenu());
        view.addAddUserListener(e -> handleAddUser());
        view.getSearchField().addActionListener(e -> {
            String query = view.getSearchField().getText().trim();
            UserInformation[] filtered = model.filterUsers(query);
            loadUserTable(filtered);
        });

        // Frame setup
        userFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        userFrame.setContentPane(view);
        userFrame.pack();
        userFrame.setVisible(true);

        userFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logoutAndClose();
            }
        });
    }

    private void loadUserTable(UserInformation[] usersList) {
        UserInformation[] users = usersList;
        DefaultTableModel tableModel = (DefaultTableModel) view.getUserTable().getModel();
        tableModel.setRowCount(0);

        for (UserInformation user : users) {
            JButton updateBtn = new JButton("Update");
            JButton deleteBtn = new JButton("Delete");

            // Add row with buttons
            tableModel.addRow(new Object[]{
                    user.username,
                    user.password,
                    user.role,
                    user.status,
                    updateBtn,
                    deleteBtn
            });
        }

        JTable table = view.getUserTable();

        table.getColumn("Update").setCellRenderer(new ButtonRenderer());
        table.getColumn("Update").setCellEditor(new ButtonEditor(row -> handleUpdateUser(users[row])));

        table.getColumn("Delete").setCellRenderer(new ButtonRenderer());
        table.getColumn("Delete").setCellEditor(new ButtonEditor(row -> handleDeleteUser(users[row])));
    }

    private void handleAddUser() {
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"user", "admin"});

        Object[] message = {
                "Username:", usernameField,
                "Password:", passwordField,
                "Role:", roleBox
        };

        int option = JOptionPane.showConfirmDialog(view, message, "Add New User", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String user = usernameField.getText().trim();
            String pass = passwordField.getText().trim();
            String role = (String) roleBox.getSelectedItem();

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Username and password cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = model.createUser(user, pass, role);
            if (success) {
                JOptionPane.showMessageDialog(view, "User added successfully.");
                loadUserTable(model.fetchAllUsers());
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleUpdateUser(UserInformation user) {
        JTextField usernameField = new JTextField(user.username);
        JTextField passwordField = new JTextField(user.password);
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"user", "admin"});
        roleBox.setSelectedItem(user.role);
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"active", "inactive"});
        statusBox.setSelectedItem(user.status);

        Object[] message = {
                "Username:", usernameField,
                "Password:", passwordField,
                "Role:", roleBox
        };

        int option = JOptionPane.showConfirmDialog(view, message, "Update User", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String newUsername = usernameField.getText().trim();
            String newPassword = passwordField.getText().trim();
            String newRole = (String) roleBox.getSelectedItem();

            boolean success = model.updateUser(user.username, newUsername, newPassword, newRole);
            if (success) {
                JOptionPane.showMessageDialog(view, "User updated successfully.");
                loadUserTable(model.fetchAllUsers());
            } else {
                JOptionPane.showMessageDialog(view, "Failed to update user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleDeleteUser(UserInformation user) {
        int confirm = JOptionPane.showConfirmDialog(view,
                "Are you sure you want to delete user: " + user.username + "?",
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = model.deleteUser(user.username);
            if (success) {
                JOptionPane.showMessageDialog(view, "User deleted.");
                loadUserTable(model.fetchAllUsers());
            } else {
                JOptionPane.showMessageDialog(view, "Failed to delete user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void returnToHomeMenu() {
        SwingUtilities.getWindowAncestor(view).dispose();
        new HomeController(model.getStub(), username, userFrame.getLocation());
    }

    private void logoutAndClose() {
        try {
            model.logout(username);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Logout error.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        SwingUtilities.getWindowAncestor(view).dispose();
        new LoginController(model.getStub(), userFrame.getLocation());
    }

    // --- ButtonRenderer class ---
    private static class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            if (value instanceof JButton) {
                return (JButton) value;
            }
            return this;
        }
    }

    // --- ButtonEditor class ---
    private static class ButtonEditor extends DefaultCellEditor {
        private final JButton button = new JButton();
        private final IntConsumer action;
        private int currentRow;

        public ButtonEditor(IntConsumer action) {
            super(new JTextField());
            this.action = action;
            button.setOpaque(true);
            button.addActionListener(e -> {
                if (action != null) action.accept(currentRow);
                fireEditingStopped();
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            currentRow = row;
            if (value instanceof JButton) {
                button.setText(((JButton) value).getText());
            }
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return button;
        }
    }
}
