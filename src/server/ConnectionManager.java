package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

import common.ChatLogger;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ConnectionManager.java
 *
 * Phase 8.6
 *
 * Responsibilities
 * ----------------
 * ✓ Leave current chat room
 * ✓ Remove client from server
 * ✓ Broadcast disconnect
 * ✓ Close streams
 * ✓ Close socket
 * ✓ Log disconnect
 * -------------------------------------------------------
 */
public final class ConnectionManager {

    /**
     * Disconnects a client safely.
     *
     * @param client ClientHandler
     */
    public static void disconnect(ClientHandler client) {

        if (client == null) {
            return;
        }

        String username = client.getUsername();

        /*
         * Remove from current room.
         */
        ChatRoom room = client.getCurrentRoom();

        if (room != null) {

            ChatRoomManager.leaveCurrentRoom(client);

        }

        /*
         * Remove from server.
         */
        if (username != null && !username.isBlank()) {

            ChatServer.removeClient(username);

            MessageService.system(
                    username + " left the chat.");

            ChatLogger.info(
                    username + " disconnected.");

        }

        closeQuietly(client.getReader());

        closeQuietly(client.getWriter());

        closeQuietly(client.getSocket());

    }

    /**
     * Close BufferedReader safely.
     */
    private static void closeQuietly(
            BufferedReader reader) {

        if (reader != null) {

            try {

                reader.close();

            } catch (IOException ignored) {
            }

        }

    }

    /**
     * Close PrintWriter safely.
     */
    private static void closeQuietly(
            PrintWriter writer) {

        if (writer != null) {

            writer.close();

        }

    }

    /**
     * Close Socket safely.
     */
    private static void closeQuietly(
            Socket socket) {

        if (socket != null) {

            try {

                if (!socket.isClosed()) {

                    socket.close();

                }

            } catch (IOException ignored) {
            }

        }

    }

    /**
     * Utility class.
     */
    private ConnectionManager() {
    }

}