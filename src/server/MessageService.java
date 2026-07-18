package server;

import common.ChatLogger;
import common.Message;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * MessageService.java
 *
 * Central service responsible for delivering
 * messages between connected clients.
 *
 * Phase 7 Features
 * ----------------
 * ✓ Broadcast messages
 * ✓ Private messages
 * ✓ System messages
 * ✓ Chat history
 * ✓ Logging integration
 * -------------------------------------------------------
 */
public final class MessageService {

    /**
     * Broadcasts a public message.
     *
     * @param sender Client sending the message
     * @param text   Message content
     */
    public static void broadcast(ClientHandler sender, String text) {

        Message message =
                Message.publicMessage(
                        sender.getUsername(),
                        text);

        String formattedMessage = message.toDisplayString();

        // Store message in history
        ChatHistory.addMessage(formattedMessage);

        // Broadcast to all connected clients except sender
        ChatServer.broadcast(
                formattedMessage,
                sender);

        // Log the message
        ChatLogger.chat(
                sender.getUsername(),
                text);

    }

    /**
     * Sends a private message.
     *
     * @param sender   Sender
     * @param receiver Receiver username
     * @param text     Message content
     */
    public static void privateMessage(
            ClientHandler sender,
            String receiver,
            String text) {

        ClientHandler target =
                ChatServer.getClient(receiver);

        if (target == null) {

            sender.sendMessage(
                    "[SERVER] User '" +
                            receiver +
                            "' is not online.");

            return;

        }

        Message message =
                Message.privateMessage(
                        sender.getUsername(),
                        receiver,
                        text);

        target.sendMessage(
                message.toDisplayString());

        sender.sendMessage(
                "[Private -> " +
                        receiver +
                        "] " +
                        text);

        ChatLogger.chat(
                sender.getUsername(),
                "[PRIVATE -> " +
                        receiver +
                        "] " +
                        text);

    }

    /**
     * Broadcasts a server notification.
     *
     * @param text Notification text
     */
    public static void system(String text) {

        Message message =
                Message.systemMessage(text);

        ChatServer.broadcast(
                message.toDisplayString());

        ChatLogger.info(text);

    }

    /**
     * Utility class.
     */
    private MessageService() {
    }

}