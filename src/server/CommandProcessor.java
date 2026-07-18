package server;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * CommandProcessor.java
 *
 * Phase 8.4
 *
 * Features
 * --------
 * ✓ Public Chat
 * ✓ Private Messages
 * ✓ Online Users
 * ✓ Chat Rooms
 * ✓ Create Room
 * ✓ Join Room
 * ✓ Leave Room
 * ✓ List Rooms
 * -------------------------------------------------------
 */
public final class CommandProcessor {

    /**
     * Processes client commands.
     *
     * @param sender Client sending command
     * @param input User input
     */
    public static void process(
            ClientHandler sender,
            String input) {

        if (input == null) {
            return;
        }

        input = input.trim();

        if (input.isEmpty()) {
            return;
        }

        /*
         * ------------------------------------
         * /users
         * ------------------------------------
         */
        if (input.equalsIgnoreCase("/users")) {

            sender.sendMessage(
                    ChatServer.getActiveUsers());

            return;
        }

        /*
         * ------------------------------------
         * /rooms
         * ------------------------------------
         */
        if (input.equalsIgnoreCase("/rooms")) {

            sender.sendMessage(
                    ChatRoomManager.getRoomList());

            return;
        }

        /*
         * ------------------------------------
         * /create <room>
         * ------------------------------------
         */
        if (input.startsWith("/create ")) {

            String roomName =
                    input.substring(8).trim();

            if (roomName.isEmpty()) {

                sender.sendMessage(
                        "[SERVER] Usage: /create <room>");

                return;
            }

            if (ChatRoomManager.createRoom(roomName)) {

                sender.sendMessage(
                        "[SERVER] Room created successfully.");

            } else {

                sender.sendMessage(
                        "[SERVER] Room already exists.");

            }

            return;
        }

        /*
         * ------------------------------------
         * /join <room>
         * ------------------------------------
         */
        if (input.startsWith("/join ")) {

            String roomName =
                    input.substring(6).trim();

            if (roomName.isEmpty()) {

                sender.sendMessage(
                        "[SERVER] Usage: /join <room>");

                return;
            }

            if (!ChatRoomManager.roomExists(roomName)) {

                sender.sendMessage(
                        "[SERVER] Room not found.");

                return;
            }

            ChatRoomManager.joinRoom(
                    sender,
                    roomName);

            sender.sendMessage(
                    "[SERVER] Joined room: "
                            + roomName);

            return;
        }

        /*
         * ------------------------------------
         * /leave
         * ------------------------------------
         */
        if (input.equalsIgnoreCase("/leave")) {

            ChatRoomManager.joinRoom(
                    sender,
                    ChatRoomManager.DEFAULT_ROOM);

            sender.sendMessage(
                    "[SERVER] Returned to Lobby.");

            return;
        }

        /*
         * ------------------------------------
         * /msg <user> <message>
         * ------------------------------------
         */
        if (input.startsWith("/msg ")) {

            String[] parts =
                    input.split("\\s+", 3);

            if (parts.length < 3) {

                sender.sendMessage(
                        "[SERVER] Usage: /msg <username> <message>");

                return;
            }

            MessageService.privateMessage(
                    sender,
                    parts[1],
                    parts[2]);

            return;
        }

        /*
         * ------------------------------------
         * Public Chat
         * ------------------------------------
         */
        MessageService.broadcast(
                sender,
                input);

    }

    /**
     * Returns true if input is command.
     */
    public static boolean isCommand(
            String input) {

        return input != null
                && input.startsWith("/");

    }

    /**
     * Utility class.
     */
    private CommandProcessor() {
    }

}