package client.controller;

import client.ClientMain;
import client.view.LoginView;
import client.model.LoginModel;
import WhatsTheWord.InvalidCredentials;
import WhatsTheWord.UserActive;
import WhatsTheWord.WhatsTheWordInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {
    private final LoginView view;
    private final LoginModel model;
    private final JFrame frame = new JFrame("Login");

    public LoginController(WhatsTheWordInterface stub, Point location) {
        this.view = new LoginView();
        this.model = new LoginModel(stub);
        frame.setLocation(location);
        setupView();
    }

    // Set up listeners and frame
    private void setupView() {
        view.addLoginListener(new LoginHandler());
        view.addDemoFillListener(e -> fillDemoCredentials());
        view.addBackListener(e -> goBack());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setVisible(true);
    }

    // Demo fill: skip IP now
    private void fillDemoCredentials() {
        view.setUsername("admin");
        view.setPassword("admin");
    }

    // Login button handler
    class LoginHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            if (username.isEmpty() || password.isEmpty()) {
                view.showMessage("All fields are required.");
                return;
            }

            login(username, password);
        }
    }

    // Login logic using passed-in stub
    private void login(String username, String password) {
        try {
            model.getStub().login(username, password);

            // Close login window
            frame.dispose();

            // Open HomeController
            new HomeController(model.getStub(), username, frame.getLocation());

        } catch (InvalidCredentials | UserActive ex) {
            view.showMessage("Login failed: " + ex.getMessage());
            view.clearFields();
        } catch (Exception ex) {
            view.showMessage("Unexpected error during login.");
        }
    }

    // Back button logic
    private void goBack() {
        frame.dispose();
        ClientMain.showStartupGUI(); // ← Replace with your actual entry method
    }
} private final LoginView view;
    private final LoginModel model;
    private final JFrame frame = new JFrame("Login");

    public LoginController(WhatsTheWordInterface stub, Point location) {
        this.view = new LoginView();
        this.model = new LoginModel(stub);
        frame.setLocation(location);
        setupView();
    }

    // Set up listeners and frame
    private void setupView() {
        view.addLoginListener(new LoginHandler());
        view.addDemoFillListener(e -> fillDemoCredentials());
        view.addBackListener(e -> goBack());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setVisible(true);
    }

    // Demo fill: skip IP now
    private void fillDemoCredentials() {
        view.setUsername("admin");
        view.setPassword("admin");
    }

// Login button handler
class LoginHandler implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            view.showMessage("All fields are required.");
            return;
        }

        login(username, password);
    }
}

    // Login logic using passed-in stub
    private void login(String username, String password) {
        try {
            model.getStub().login(username, password);

            // Close login window
            frame.dispose();

            // Open HomeController
            new HomeController(model.getStub(), username, frame.getLocation());

        } catch (InvalidCredentials | UserActive ex) {
            view.showMessage("Login failed: " + ex.getMessage());
            view.clearFields();
        } catch (Exception ex) {
            view.showMessage("Unexpected error during login.");
        }
    }

    // Back button logic
    private void goBack() {
        frame.dispose();
        ClientMain.showStartupGUI(); // ← Replace with your actual entry method
    }
}
