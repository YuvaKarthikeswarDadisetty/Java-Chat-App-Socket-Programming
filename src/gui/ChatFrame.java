package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatFrame.java
 *
 * Phase 9.4
 *
 * Features
 * --------
 * ✓ ChatPanel
 * ✓ MessageInputPanel
 * ✓ Status Bar
 * ✓ Modular Layout
 * -------------------------------------------------------
 */
public class ChatFrame extends JFrame {

    /**
     * Chat display.
     */
    private final ChatPanel chatPanel;

    /**
     * Message input panel.
     */
    private final MessageInputPanel inputPanel;

    /**
     * Status bar.
     */
    private final JLabel statusLabel;

    /**
     * Constructor.
     */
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

        chatPanel =
                new ChatPanel();

        add(chatPanel,
                BorderLayout.CENTER);

        inputPanel =
                new MessageInputPanel();

        add(inputPanel,
                BorderLayout.SOUTH);

        /*
         * Press ENTER to Send.
         */
        getRootPane().setDefaultButton(
                inputPanel.getSendButton());

    }

    /**
     * Initializes frame.
     */
    private void initializeFrame() {

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setSize(900, 600);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

    }

    /**
     * Appends chat message.
     */
    public void appendMessage(String message) {

        chatPanel.appendMessage(message);

    }

    /**
     * Updates connection status.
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
     * Returns MessageInputPanel.
     */
    public MessageInputPanel getInputPanel() {

        return inputPanel;

    }

    /**
     * Standalone test.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatFrame frame =
                    new ChatFrame();

            frame.setVisible(true);

            frame.setStatus("Connected");

            frame.appendMessage("=================================");
            frame.appendMessage(" Java Socket Chat");
            frame.appendMessage("=================================");
            frame.appendMessage("");
            frame.appendMessage("Alice : Hello");
            frame.appendMessage("Bob : Hi");
            frame.appendMessage("[SYSTEM] Phase 9.4 Loaded");

        });

    }

}