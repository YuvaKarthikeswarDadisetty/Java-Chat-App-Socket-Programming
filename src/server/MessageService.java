package server;

import common.ChatLogger;
import common.Message;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * MessageService.java
 *
 * Phase 8.3
 *
 * Responsibilities
 * ----------------
 * ✓ Room-based public messaging
 * ✓ Private messaging
 * ✓ System messaging
 * ✓ Chat history
 * ✓ Logging
 * -------------------------------------------------------
 */
public final class MessageService {

    /**
     * Broadcasts a public message only to members
     * of the sender's current room.
     */
    public static void broadcast(
            ClientHandler sender,
            String text) {

        ChatRoom room = sender.getCurrentRoom();

        if (room == null) {

            sender.sendMessage(
                    "[SERVER] You are not inside a chat room.");

            return;

        }

        Message message =
                Message.publicMessage(
                        sender.getUsername(),
                        text);

        String formattedMessage =
                "[" + room.getName() + "] "
                        + message.toDisplayString();

        // Store in history
        ChatHistory.addMessage(formattedMessage);

        // Send only to members of this room
        for (ClientHandler member
                : room.getMembers()) {

            member.sendMessage(formattedMessage);

        }

        ChatLogger.chat(
                sender.getUsername(),
                "[" + room.getName() + "] "
                        + text);

    }

    /**
     * Sends a private message.
     */
    public static void privateMessage(
            ClientHandler sender,
            String receiver,
            String text) {

        ClientHandler target =
                ChatServer.getClient(receiver);

        if (target == null) {

            sender.sendMessage(
                    "[SERVER] User '"
                            + receiver
                            + "' is not online.");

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
                "[Private -> "
                        + receiver
                        + "] "
                        + text);

        ChatLogger.chat(
                sender.getUsername(),
                "[PRIVATE -> "
                        + receiver
                        + "] "
                        + text);

    }

    /**
     * Broadcasts a system message to all users.
     */
    public static void system(String text) {

        Message message =
                Message.systemMessage(text);

        ChatServer.broadcast(
                message.toDisplayString());

        ChatLogger.info(text);

    }

    /**
     * Broadcasts a system message to a room.
     */
    public static void roomSystem(
            ChatRoom room,
            String text) {

        if (room == null) {
            return;
        }

        Message message =
                Message.systemMessage(text);

        for (ClientHandler member
                : room.getMembers()) {

            member.sendMessage(
                    message.toDisplayString());

        }

        ChatLogger.info(
                "[" + room.getName() + "] "
                        + text);

    }

    /**
     * Utility class.
     */
    private MessageService() {
    }

}