package gui;

import javax.swing.*;
import java.awt.*;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatPanel.java
 *
 * Phase 9.3
 *
 * Features
 * --------
 * ✓ Scrollable Chat Area
 * ✓ Read-only Messages
 * ✓ Auto Scroll
 * ✓ Message Appending
 * ✓ Clear Chat
 * -------------------------------------------------------
 */
public class ChatPanel extends JPanel {

    /**
     * Chat display area.
     */
    private final JTextArea chatArea;

    /**
     * Constructor.
     */
    public ChatPanel() {

        setLayout(new BorderLayout());

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14));

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane =
                new JScrollPane(chatArea);

        add(scrollPane, BorderLayout.CENTER);

    }

    /**
     * Appends a message.
     *
     * @param message Chat message
     */
    public void appendMessage(String message) {

        chatArea.append(message);

        chatArea.append("\n");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());

    }

    /**
     * Clears the chat area.
     */
    public void clearChat() {

        chatArea.setText("");

    }

    /**
     * Sets entire chat text.
     */
    public void setChat(String text) {

        chatArea.setText(text);

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());

    }

    /**
     * Returns chat component.
     */
    public JTextArea getChatArea() {

        return chatArea;

    }

}