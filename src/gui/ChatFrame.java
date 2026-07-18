package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatFrame.java
 *
 * Phase 9.3
 *
 * Features
 * --------
 * ✓ ChatPanel Integration
 * ✓ Message Input
 * ✓ Send Button
 * ✓ Status Bar
 * ✓ Auto Scroll
 * ✓ Ready for UserPanel
 * ✓ Ready for RoomPanel
 * -------------------------------------------------------
 */
public class ChatFrame extends JFrame {

    /**
     * Chat display panel.
     */
    private final ChatPanel chatPanel;

    /**
     * Message input field.
     */
    private final JTextField messageField;

    /**
     * Send button.
     */
    private final JButton sendButton;

    /**
     * Connection status.
     */
    private final JLabel statusLabel;

    /**
     * Constructor.
     */
    public ChatFrame() {

        super("Java Socket Chat");

        initializeFrame();

        /*
         * -----------------------------
         * Status Bar
         * -----------------------------
         */
        statusLabel = new JLabel("Status : Disconnected");

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10));

        add(statusLabel, BorderLayout.NORTH);

        /*
         * -----------------------------
         * Chat Panel
         * -----------------------------
         */
        chatPanel = new ChatPanel();

        add(chatPanel, BorderLayout.CENTER);

        /*
         * -----------------------------
         * Bottom Panel
         * -----------------------------
         */
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));

        messageField = new JTextField();

        sendButton = new JButton("Send");

        bottomPanel.add(
                messageField,
                BorderLayout.CENTER);

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        /*
         * Press ENTER to Send
         */
        getRootPane().setDefaultButton(sendButton);

    }

    /**
     * Initializes frame.
     */
    private void initializeFrame() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(900, 600);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

    }

    /**
     * Appends a message.
     */
    public void appendMessage(String message) {

        chatPanel.appendMessage(message);

    }

    /**
     * Clears message input.
     */
    public void clearInput() {

        messageField.setText("");

    }

    /**
     * Returns input text.
     */
    public String getInputText() {

        return messageField.getText().trim();

    }

    /**
     * Updates status.
     */
    public void setStatus(String status) {

        statusLabel.setText(
                "Status : " + status);

    }

    /**
     * Returns ChatPanel.
     */
    public ChatPanel getChatPanel() {

        return chatPanel;

    }

    /**
     * Returns send button.
     */
    public JButton getSendButton() {

        return sendButton;

    }

    /**
     * Returns message field.
     */
    public JTextField getMessageField() {

        return messageField;

    }

    /**
     * Enables/Disables input controls.
     */
    public void setInputEnabled(boolean enabled) {

        messageField.setEnabled(enabled);

        sendButton.setEnabled(enabled);

    }

    /**
     * Gives focus to message box.
     */
    public void focusInput() {

        messageField.requestFocusInWindow();

    }

    /**
     * Test entry point.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatFrame frame = new ChatFrame();

            frame.setVisible(true);

            frame.setStatus("Connected");

            frame.appendMessage("=================================");
            frame.appendMessage(" Welcome to Java Socket Chat");
            frame.appendMessage("=================================");
            frame.appendMessage("");
            frame.appendMessage("Alice : Hello Everyone!");
            frame.appendMessage("Bob : Hi Alice!");
            frame.appendMessage("Charlie : Good Morning!");
            frame.appendMessage("");
            frame.appendMessage("[SYSTEM] GUI Loaded Successfully.");

        });

    }

}