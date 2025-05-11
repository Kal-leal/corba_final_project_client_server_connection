package client.controller;

import client.ClientMain;
import client.model.RegistrationModel;
import client.view.RegistrationView;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class handles the functionality on the Registration view
 * It also validates the behavior of user inputs
 */
public class RegistrationController {
    private final RegistrationView view;
    private final RegistrationModel model;
    private final JFrame frame = new JFrame("Registration");

    public RegistrationController(WhatsTheWordInterface stub) {
        this.view = new RegistrationView();
        this.model = new RegistrationModel(stub);
        setupView();
    }

    // Set up listeners and show frame
    private void setupView() {
        view.addRegisterListener(new RegisterHandler());
        //view.addBackListener(e -> goBack());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Back button logic
//    private void goBack() {
//        frame.dispose();
//        ClientMain.showStartupGUI();
//    }

    // Button listener for registration
    class RegisterHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            if (username.isEmpty() || password.isEmpty()) {
                view.showMessage("All fields are required.");
                return;
            }

            if (!isValidUsername(username) || !isValidPassword(password)) {
                view.showMessage("Invalid username or password format.");
                return;
            }

            view.showLoading(true);  // Show loading
            SwingUtilities.invokeLater(() -> register(username, password));
        }
    }

    // Attempt to register user
    private void register(String username, String password) {
        try {
            String result = model.register(username, password);

            view.showLoading(false); // Hide loading

            if ("OK".equalsIgnoreCase(result)) {
                view.showMessage("Registration successful, redirecting to home.");
                frame.dispose();
                Point windowLocation = frame.getLocation();
                //new HomeController(model.getStub(), username, windowLocation);
            } else {
                view.showMessage("Registration failed: " + result);
            }

        } catch (Exception ex) {
            view.showLoading(false); // Hide loading
            view.showMessage("Unexpected error during registration: " + ex.getMessage());
        }
    }

    // Username validation (No special characters)
    private boolean isValidUsername(String username) {
        return username.matches("^[a-zA-Z0-9._-]{3,}$");
    }

    // Password validation (Min 8 chars, 1 number)
    private boolean isValidPassword(String password) {
        return password.matches("^(?=.*[0-9])(?=.*[a-zA-Z]).{8,}$");
    }
}
