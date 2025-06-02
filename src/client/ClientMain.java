package client;

import client.controller.LoginController;
import client.controller.RegistrationController;
import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.WhatsTheWordInterfaceHelper;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Properties;

public class ClientMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ClientMain::showStartupGUI);
    }

    public static void showStartupGUI() {
        JFrame frame = new JFrame("Connect to Server");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(500, 500));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel ipLabel = new JLabel("Server IP:");
        JTextField ipField = new JTextField("localhost", 15);
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        // Row 0: IP Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        panel.add(ipLabel, gbc);

        // Row 0: IP Field
        gbc.gridx = 1;
        panel.add(ipField, gbc);

        // Row 1: Login Button
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(loginButton, gbc);

        // Row 2: Register Button
        gbc.gridy = 2;
        panel.add(registerButton, gbc);

        loginButton.addActionListener(e -> {
            String ip = ipField.getText().trim();
            WhatsTheWordInterface stub = connectToCORBA(ip, frame);
            if (stub != null) {
                frame.dispose();
                Point location = frame.getLocation();
                new LoginController(stub, location);
            }
        });

        registerButton.addActionListener(e -> {
            String ip = ipField.getText().trim();
            WhatsTheWordInterface stub = connectToCORBA(ip, frame);
            if (stub != null) {
                new RegistrationController(stub, frame.getLocation());
                frame.dispose();
            }
        });

        frame.setContentPane(panel);
        frame.pack();
        frame.setVisible(true);
    }


    private static WhatsTheWordInterface connectToCORBA(String ip, Component parent) {
        try {
            Properties props = new Properties();
            props.put("org.omg.CORBA.ORBInitialPort", "9999"); // Hardcoded port
            props.put("org.omg.CORBA.ORBInitialHost", ip);

            ORB orb = ORB.init(new String[]{}, props);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            return WhatsTheWordInterfaceHelper.narrow(ncRef.resolve_str("WhatsTheWordService"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Failed to connect to CORBA server at " + ip,
                    "Connection Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
