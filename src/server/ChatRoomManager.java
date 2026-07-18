package server;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatRoomManager.java
 *
 * Central manager for all chat rooms.
 *
 * Responsibilities
 * ----------------
 * ✓ Create rooms
 * ✓ Join rooms
 * ✓ Leave rooms
 * ✓ List rooms
 * ✓ Default Lobby room
 * -------------------------------------------------------
 */
public final class ChatRoomManager {

    /**
     * All chat rooms.
     */
    private static final Map<String, ChatRoom> ROOMS =
            new ConcurrentHashMap<>();

    /**
     * Default room.
     */
    public static final String DEFAULT_ROOM = "Lobby";

    static {

        ROOMS.put(DEFAULT_ROOM,
                new ChatRoom(DEFAULT_ROOM));

    }

    /**
     * Creates a room.
     *
     * @param roomName Room name
     * @return true if created
     */
    public static boolean createRoom(String roomName) {

        if (roomName == null) {
            return false;
        }

        roomName = roomName.trim();

        if (roomName.isEmpty()) {
            return false;
        }

        return ROOMS.putIfAbsent(
                roomName,
                new ChatRoom(roomName)) == null;

    }

    /**
     * Returns room.
     */
    public static ChatRoom getRoom(String roomName) {

        return ROOMS.get(roomName);

    }

    /**
     * Returns true if room exists.
     */
    public static boolean roomExists(String roomName) {

        return ROOMS.containsKey(roomName);

    }

    /**
     * Joins a client to a room.
     */
    public static boolean joinRoom(
            ClientHandler client,
            String roomName) {

        ChatRoom room = ROOMS.get(roomName);

        if (room == null) {

            return false;

        }

        // Leave current room
        leaveCurrentRoom(client);

        room.addMember(client);

        client.setCurrentRoom(room);

        roomBroadcast(
                room,
                "[SYSTEM] "
                        + client.getUsername()
                        + " joined "
                        + room.getName(),
                client);

        return true;

    }

    /**
     * Removes client from current room.
     */
    public static void leaveCurrentRoom(
            ClientHandler client) {

        ChatRoom room =
                client.getCurrentRoom();

        if (room == null) {
            return;
        }

        room.removeMember(client);

        roomBroadcast(
                room,
                "[SYSTEM] "
                        + client.getUsername()
                        + " left "
                        + room.getName(),
                client);

    }

    /**
     * Sends message to everyone inside room.
     */
    public static void roomBroadcast(
            ChatRoom room,
            String message,
            ClientHandler sender) {

        if (room == null) {
            return;
        }

        for (ClientHandler member
                : room.getMembers()) {

            if (member != sender) {

                member.sendMessage(message);

            }

        }

    }

    /**
     * Returns room list.
     */
    public static String getRoomList() {

        StringBuilder builder =
                new StringBuilder();

        builder.append("\n===== Chat Rooms =====\n");

        Set<String> roomNames =
                ROOMS.keySet();

        for (String room : roomNames) {

            builder.append("• ")
                    .append(room)
                    .append(" (")
                    .append(
                            ROOMS.get(room).size())
                    .append(" users)")
                    .append('\n');

        }

        builder.append("======================");

        return builder.toString();

    }

    /**
     * Returns all rooms.
     */
    public static Map<String, ChatRoom> getRooms() {

        return ROOMS;

    }

    /**
     * Utility class.
     */
    private ChatRoomManager() {
    }

}