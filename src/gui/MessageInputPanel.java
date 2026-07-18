package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * MessageInputPanel.java
 *
 * Phase 9.4
 *
 * Features
 * --------
 * ✓ Message Input
 * ✓ Send Button
 * ✓ Enter Key Support
 * ✓ Enable/Disable Input
 * -------------------------------------------------------
 */
public class MessageInputPanel extends JPanel {

    /**
     * Message input field.
     */
    private final JTextField messageField;

    /**
     * Send button.
     */
    private final JButton sendButton;

    /**
     * Constructor.
     */
    public MessageInputPanel() {

        setLayout(new BorderLayout(10, 0));

        messageField = new JTextField();

        sendButton = new JButton("Send");

        add(messageField, BorderLayout.CENTER);

        add(sendButton, BorderLayout.EAST);

    }

    /**
     * Returns message text.
     */
    public String getMessage() {

        return messageField.getText().trim();

    }

    /**
     * Clears input field.
     */
    public void clearMessage() {

        messageField.setText("");

    }

    /**
     * Enables/Disables controls.
     */
    public void setInputEnabled(boolean enabled) {

        messageField.setEnabled(enabled);

        sendButton.setEnabled(enabled);

    }

    /**
     * Focuses input field.
     */
    public void requestInputFocus() {

        messageField.requestFocusInWindow();

    }

    /**
     * Returns message field.
     */
    public JTextField getMessageField() {

        return messageField;

    }

    /**
     * Returns send button.
     */
    public JButton getSendButton() {

        return sendButton;

    }

}