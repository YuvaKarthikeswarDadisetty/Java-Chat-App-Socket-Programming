package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * LoginFrame.java
 *
 * Phase 9.1
 *
 * Features
 * --------
 * ✓ Username
 * ✓ Server Host
 * ✓ Server Port
 * ✓ Connect Button
 * ✓ Basic Validation
 * -------------------------------------------------------
 */
public class LoginFrame extends JFrame {

    private final JTextField usernameField;
    private final JTextField hostField;
    private final JTextField portField;

    private final JButton connectButton;

    public LoginFrame() {

        super("Java Chat - Login");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(400, 250);

        setLocationRelativeTo(null);

        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel(
                "Java Socket Chat",
                SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;

        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;

        usernameField = new JTextField();

        panel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(new JLabel("Server:"), gbc);

        gbc.gridx = 1;

        hostField = new JTextField("localhost");

        panel.add(hostField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;

        panel.add(new JLabel("Port:"), gbc);

        gbc.gridx = 1;

        portField = new JTextField("5000");

        panel.add(portField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        connectButton = new JButton("Connect");

        panel.add(connectButton, gbc);

        add(panel);

        registerEvents();

    }

    /**
     * Registers button events.
     */
    private void registerEvents() {

        connectButton.addActionListener(e -> connect());

        getRootPane().setDefaultButton(connectButton);

    }

    /**
     * Validates login details.
     */
    private void connect() {

        String username = usernameField.getText().trim();

        String host = hostField.getText().trim();

        String portText = portField.getText().trim();

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username cannot be empty.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE);

            return;

        }

        int port;

        try {

            port = Integer.parseInt(portText);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid port number.",
                    "Validation",
                    JOptionPane.ERROR_MESSAGE);

            return;

        }

        /*
         * Phase 9.7:
         * GUIClient will be launched here.
         */
        JOptionPane.showMessageDialog(
                this,
                "Connection successful!\n"
                        + "Username : " + username
                        + "\nHost : " + host
                        + "\nPort : " + port);

        /*
         * Placeholder until GUIClient is implemented.
         */

    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame = new LoginFrame();

            frame.setVisible(true);

        });

    }

}