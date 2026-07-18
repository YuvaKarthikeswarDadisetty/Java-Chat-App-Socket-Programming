package server;

import common.ChatLogger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatServer.java
 *
 * Phase 7.5
 *
 * Features
 * --------
 * ✓ Thread-safe client registry
 * ✓ Username validation
 * ✓ Client lookup
 * ✓ Broadcast messaging
 * ✓ Active user list
 * ✓ Server logging
 * ✓ Service-based architecture support
 * -------------------------------------------------------
 */
public class ChatServer {

    private static final int PORT = 5000;

    /**
     * username -> ClientHandler
     */
    private static final Map<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    /**
     * Starts the chat server.
     */
    public void startServer() {

        ChatLogger.info("========================================");
        ChatLogger.info(" JAVA CHAT SERVER STARTED ");
        ChatLogger.info(" Listening on Port : " + PORT);
        ChatLogger.info("========================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {

                Socket socket = serverSocket.accept();

                ChatLogger.info(
                        "Client Connected : "
                                + socket.getInetAddress()
                                + ":" + socket.getPort());

                Thread clientThread =
                        new Thread(new ClientHandler(socket));

                clientThread.start();

            }

        } catch (IOException exception) {

            ChatLogger.error(
                    "Server Error : "
                            + exception.getMessage());

        }

    }

    /**
     * Registers a client.
     *
     * @return true if registration succeeds.
     */
    public static boolean registerClient(
            String username,
            ClientHandler handler) {

        boolean registered =
                clients.putIfAbsent(username, handler) == null;

        if (registered) {

            ChatLogger.info(
                    username
                            + " registered. Active Clients : "
                            + clients.size());

        }

        return registered;

    }

    /**
     * Removes a client.
     */
    public static void removeClient(String username) {

        if (username == null) {
            return;
        }

        clients.remove(username);

        ChatLogger.info(
                username
                        + " removed. Active Clients : "
                        + clients.size());

    }

    /**
     * Returns true if username exists.
     */
    public static boolean usernameExists(String username) {

        return clients.containsKey(username);

    }

    /**
     * Finds a client by username.
     */
    public static ClientHandler getClient(String username) {

        return clients.get(username);

    }

    /**
     * Broadcast to every connected client.
     */
    public static void broadcast(String message) {

        for (ClientHandler client : clients.values()) {

            client.sendMessage(message);

        }

    }

    /**
     * Broadcast to everyone except sender.
     */
    public static void broadcast(
            String message,
            ClientHandler sender) {

        for (ClientHandler client : clients.values()) {

            if (client != sender) {

                client.sendMessage(message);

            }

        }

    }

    /**
     * Returns online users.
     */
    public static String getActiveUsers() {

        if (clients.isEmpty()) {

            return "No users are currently online.";

        }

        StringBuilder builder =
                new StringBuilder();

        builder.append("===== Online Users =====\n");

        for (String username : clients.keySet()) {

            builder.append("• ")
                    .append(username)
                    .append('\n');

        }

        builder.append("========================");

        return builder.toString();

    }

    /**
     * Returns active client count.
     */
    public static int getClientCount() {

        return clients.size();

    }

    public static void main(String[] args) {

        new ChatServer().startServer();

    }

}