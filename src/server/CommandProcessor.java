package server;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * CommandProcessor.java
 *
 * Phase 5 Features
 * ----------------
 * ✓ Parses chat commands
 * ✓ Handles /users
 * ✓ Handles /msg
 * ✓ Falls back to public broadcast
 * -------------------------------------------------------
 */
public class CommandProcessor {

    /**
     * Process a client message.
     *
     * @param sender  Client who sent the message
     * @param message Raw message
     */
    public static void process(ClientHandler sender, String message) {

        if (message == null || message.trim().isEmpty()) {
            return;
        }

        message = message.trim();

        if (message.startsWith("/users")) {
            sender.sendMessage(ChatServer.getActiveUsers());
            return;
        }

        if (message.startsWith("/msg ")) {

            String[] parts = message.split("\\s+", 3);

            if (parts.length < 3) {
                sender.sendMessage(
                        "Usage: /msg <username> <message>");
                return;
            }

            String targetUsername = parts[1];
            String privateMessage = parts[2];

            ClientHandler target =
                    ChatServer.getClient(targetUsername);

            if (target == null) {

                sender.sendMessage(
                        "[SERVER] User '" +
                        targetUsername +
                        "' not found.");

                return;
            }

            target.sendMessage(
                    "[Private] " +
                    sender.getUsername() +
                    ": " +
                    privateMessage);

            sender.sendMessage(
                    "[Private -> " +
                    targetUsername +
                    "] " +
                    privateMessage);

            return;
        }

        /*
         * Default behaviour:
         * Public chat message.
         */
        ChatServer.broadcast(
                "[" +
                sender.getUsername() +
                "] " +
                message,
                sender);

    }

    /**
     * Utility class.
     */
    private CommandProcessor() {
    }

}