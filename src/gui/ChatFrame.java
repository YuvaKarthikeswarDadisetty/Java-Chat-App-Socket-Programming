package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatFrame.java
 *
 * Phase 9.2
 *
 * Features
 * --------
 * ✓ Chat Area
 * ✓ Message Input
 * ✓ Send Button
 * ✓ Status Bar
 * ✓ Auto Scroll
 * ✓ Professional Layout
 * -------------------------------------------------------
 */
public class ChatFrame extends JFrame {

    /**
     * Chat display area.
     */
    private final JTextArea chatArea;

    /**
     * Message input.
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

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(900, 600);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        /*
         * -----------------------------
         * Chat Area
         * -----------------------------
         */
        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setFont(
                new Font("Monospaced",
                        Font.PLAIN,
                        14));

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        JScrollPane chatScroll =
                new JScrollPane(chatArea);

        add(chatScroll, BorderLayout.CENTER);

        /*
         * -----------------------------
         * Bottom Panel
         * -----------------------------
         */
        JPanel bottomPanel =
                new JPanel(new BorderLayout(10, 0));

        messageField =
                new JTextField();

        sendButton =
                new JButton("Send");

        bottomPanel.add(
                messageField,
                BorderLayout.CENTER);

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST);

        add(bottomPanel,
                BorderLayout.SOUTH);

        /*
         * -----------------------------
         * Status Bar
         * -----------------------------
         */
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

        /*
         * Press ENTER to send.
         */
        getRootPane().setDefaultButton(sendButton);

    }

    /**
     * Appends text to chat.
     *
     * @param message Chat message
     */
    public void appendMessage(String message) {

        chatArea.append(message + "\n");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());

    }

    /**
     * Clears input field.
     */
    public void clearInput() {

        messageField.setText("");

    }

    /**
     * Returns current input.
     */
    public String getInputText() {

        return messageField.getText().trim();

    }

    /**
     * Updates connection status.
     */
    public void setStatus(String status) {

        statusLabel.setText(
                "Status : " + status);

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
     * Standalone testing.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatFrame frame =
                    new ChatFrame();

            frame.setVisible(true);

            frame.appendMessage(
                    "Welcome to Java Socket Chat");

            frame.appendMessage(
                    "Phase 9.2 GUI Loaded Successfully.");

        });

    }

}