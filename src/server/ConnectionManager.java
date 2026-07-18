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
 * Handles cleanup when a client disconnects.
 *
 * Responsibilities
 * ----------------
 * ✓ Remove client from server
 * ✓ Broadcast leave message
 * ✓ Close streams
 * ✓ Close socket
 * ✓ Log disconnect
 * -------------------------------------------------------
 */
public final class ConnectionManager {

    /**
     * Disconnects a client safely.
     *
     * @param client ClientHandler instance
     */
    public static void disconnect(ClientHandler client) {

        String username = client.getUsername();

        if (username != null && !username.isBlank()) {

            ChatServer.removeClient(username);

            MessageService.system(username + " left the chat.");

            ChatLogger.info(username + " disconnected.");

        }

        closeQuietly(client.getReader());
        closeQuietly(client.getWriter());
        closeQuietly(client.getSocket());

    }

    /**
     * Closes BufferedReader safely.
     */
    private static void closeQuietly(BufferedReader reader) {

        if (reader != null) {

            try {

                reader.close();

            } catch (IOException ignored) {
            }

        }

    }

    /**
     * Closes PrintWriter safely.
     */
    private static void closeQuietly(PrintWriter writer) {

        if (writer != null) {

            writer.close();

        }

    }

    /**
     * Closes Socket safely.
     */
    private static void closeQuietly(Socket socket) {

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