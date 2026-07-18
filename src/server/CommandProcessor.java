package server;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * CommandProcessor.java
 *
 * Phase 6 Features
 * ----------------
 * ✓ Command parsing only
 * ✓ Delegates message delivery to MessageService
 * ✓ Supports public chat
 * ✓ Supports private messaging
 * ✓ Supports online user listing
 * -------------------------------------------------------
 */
public final class CommandProcessor {

    /**
     * Processes a client command or message.
     *
     * @param sender Client sending the command
     * @param input  Raw user input
     */
    public static void process(ClientHandler sender, String input) {

        if (input == null) {
            return;
        }

        input = input.trim();

        if (input.isEmpty()) {
            return;
        }

        /*
         * -------------------------------------
         * /users
         * -------------------------------------
         */
        if (input.equalsIgnoreCase("/users")) {

            sender.sendMessage(ChatServer.getActiveUsers());

            return;
        }

        /*
         * -------------------------------------
         * /msg <username> <message>
         * -------------------------------------
         */
        if (input.startsWith("/msg ")) {

            String[] parts = input.split("\\s+", 3);

            if (parts.length < 3) {

                sender.sendMessage(
                        "[SERVER] Usage: /msg <username> <message>");

                return;

            }

            String receiver = parts[1];
            String message = parts[2];

            MessageService.privateMessage(
                    sender,
                    receiver,
                    message);

            return;

        }

        /*
         * -------------------------------------
         * Public Chat
         * -------------------------------------
         */
        MessageService.broadcast(
                sender,
                input);

    }

    /**
     * Returns true if the input is a command.
     */
    public static boolean isCommand(String input) {

        return input != null
                && input.trim().startsWith("/");

    }

    /**
     * Utility class.
     */
    private CommandProcessor() {
    }

}