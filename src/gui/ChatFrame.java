package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatFrame.java
 *
 * Phase 9.5
 *
 * Features
 * --------
 * ✓ UserPanel
 * ✓ ChatPanel
 * ✓ MessageInputPanel
 * ✓ Status Bar
 * -------------------------------------------------------
 */
public class ChatFrame extends JFrame {

    private final UserPanel userPanel;

    private final ChatPanel chatPanel;

    private final MessageInputPanel inputPanel;

    private final JLabel statusLabel;

    public ChatFrame() {

        super("Java Socket Chat");

        initializeFrame();

        statusLabel =
                new JLabel("Status : Disconnected");

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10));

        add(statusLabel,
                BorderLayout.NORTH);

        userPanel =
                new UserPanel();

        add(userPanel,
                BorderLayout.WEST);

        chatPanel =
                new ChatPanel();

        add(chatPanel,
                BorderLayout.CENTER);

        inputPanel =
                new MessageInputPanel();

        add(inputPanel,
                BorderLayout.SOUTH);

        getRootPane().setDefaultButton(
                inputPanel.getSendButton());

    }

    private void initializeFrame() {

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setSize(1100, 650);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

    }

    public void appendMessage(String message) {

        chatPanel.appendMessage(message);

    }

    public void setStatus(String status) {

        statusLabel.setText(
                "Status : " + status);

    }

    public ChatPanel getChatPanel() {

        return chatPanel;

    }

    public UserPanel getUserPanel() {

        return userPanel;

    }

    public MessageInputPanel getInputPanel() {

        return inputPanel;

    }

    /**
     * GUI Test
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatFrame frame =
                    new ChatFrame();

            frame.setVisible(true);

            frame.setStatus("Connected");

            frame.appendMessage("================================");
            frame.appendMessage(" Java Socket Chat");
            frame.appendMessage("================================");
            frame.appendMessage("");

            frame.appendMessage("Alice : Hello");
            frame.appendMessage("Bob : Hi");

            frame.appendMessage("[SYSTEM] User Panel Loaded");

            frame.getUserPanel().addUser("Alice");
            frame.getUserPanel().addUser("Bob");
            frame.getUserPanel().addUser("Charlie");
            frame.getUserPanel().addUser("David");

        });

    }

}