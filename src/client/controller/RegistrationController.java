package client.controller;

import client.ClientMain;
import client.model.RegistrationModel;
import client.view.RegistrationView;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationController {
    private final RegistrationView view;
    private final RegistrationModel model;
    private final JFrame frame = new JFrame("Registration");

    public RegistrationController(WhatsTheWordInterface stub, Point location) {
        this.view = new RegistrationView();
        this.model = new RegistrationModel(stub);
        setupView();
        frame.setLocation(location);
    }

    // Set up listeners and show frame
    private void setupView() {
        view.addRegisterListener(new RegisterHandler());
        view.addBackListener(e -> goBack());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setVisible(true);
    }

    // Back button logic
    private void goBack() {
        frame.dispose();
        ClientMain.showStartupGUI(); // Replace this with your main menu launcher
    }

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

            register(username, password);
        }
    }

    // Attempt to register user
    private void register(String username, String password) {
        try {
            String result = model.register(username, password);

            if ("OK".equalsIgnoreCase(result)) {
                view.showMessage("Registration successful, redirecting to home.");
                frame.dispose();
                Point windowLocation = frame.getLocation();
                new HomeController(model.getStub(), username, windowLocation);
            } else {
                view.showMessage("Registration failed: " + result);
            }

        } catch (Exception ex) {
            view.showMessage("Unexpected error during registration: " + ex.getMessage());
        }
    }

}
