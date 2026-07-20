package gui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField usernameField;
    private final JButton connectButton;

    private final ChatClientGUI controller;

    public LoginFrame(ChatClientGUI controller) {

        this.controller = controller;

        setTitle("Java Socket Chat - Login");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel(
                "Java Socket Chat",
                SwingConstants.CENTER);

        titleLabel.setFont(new Font(
                "Arial",
                Font.BOLD,
                22));

        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 1, 5, 5));

        JLabel usernameLabel = new JLabel("Username:");

        usernameField = new JTextField();

        centerPanel.add(usernameLabel);
        centerPanel.add(usernameField);

        panel.add(centerPanel, BorderLayout.CENTER);

        connectButton = new JButton("Connect");

        panel.add(connectButton, BorderLayout.SOUTH);

        add(panel);

        connectButton.addActionListener(e -> connect());

        usernameField.addActionListener(e -> connect());

    }

    /**
     * Validate username and request connection.
     */
    private void connect() {

        String username =
                usernameField.getText().trim();

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username cannot be empty.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);

            return;

        }

        connectButton.setEnabled(false);

        boolean success =
                controller.connect(username);

        if (!success) {

            connectButton.setEnabled(true);

        }

    }

}