package client;

import client.controller.LoginController;
import client.controller.RegistrationController;
import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.WhatsTheWordInterfaceHelper;
import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.WhatsTheWordInterfaceHelper;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import javax.swing.*;
import java.awt.*;
import java.util.Properties;

public class ClientMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ClientMain::showStartupGUI);
    }

    public static void showStartupGUI() {
        JFrame frame = new JFrame("Connect to What's The Word Server");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 248, 240)); // light cream background
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        panel.setPreferredSize(new Dimension(500, 500));  // 👈 ensure preferred size

        Font titleFont = new Font("Montserrat", Font.BOLD, 26);
        Font mainFont = new Font("Montserrat", Font.PLAIN, 18);

        JLabel titleLabel = new JLabel("Connect to Server");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(101, 67, 33)); // dark coffee brown
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        panel.add(titleLabel);

        JLabel ipLabel = new JLabel("Server IP:");
        ipLabel.setFont(mainFont);
        ipLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(ipLabel);

        JTextField ipField = new JTextField("localhost", 15);
        ipField.setMaximumSize(new Dimension(300, 40));
        ipField.setFont(mainFont);
        panel.add(ipField);
        panel.add(Box.createVerticalStrut(20));

        JButton loginButton = createStyledButton("🔐 Login", mainFont);
        JButton registerButton = createStyledButton("📝 Register", mainFont);

        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(registerButton);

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
        frame.setMinimumSize(new Dimension(500, 500));   // 👈 prevent shrinking below 500x500
        frame.setSize(500, 500);                         // 👈 explicitly set size
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


    private static JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 50));
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBackground(new Color(210, 180, 140)); // light brown / tan
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 2, true)); // dark brown border
        return button;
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
