package server;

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
 * Phase 5 Features
 * ----------------
 * ✓ Thread-safe username registry
 * ✓ Unique username validation support
 * ✓ Client lookup by username
 * ✓ Broadcast messaging
 * ✓ Active user listing
 * -------------------------------------------------------
 */
public class ChatServer {

    private static final int PORT = 5000;

    /**
     * username -> ClientHandler
     */
    private static final Map<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    public void startServer() {

        System.out.println("==================================================");
        System.out.println("        JAVA CHAT SERVER STARTED");
        System.out.println("==================================================");
        System.out.println("Listening on Port : " + PORT);
        System.out.println("Waiting for clients...");
        System.out.println("==================================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println();
                System.out.println("Client Connected : "
                        + socket.getInetAddress()
                        + ":" + socket.getPort());

                Thread thread = new Thread(new ClientHandler(socket));
                thread.start();

            }

        } catch (IOException exception) {

            System.out.println("Server Error : " + exception.getMessage());

        }

    }

    /**
     * Registers a username.
     *
     * @return true if username was registered.
     */
    public static boolean registerClient(
            String username,
            ClientHandler handler) {

        return clients.putIfAbsent(username, handler) == null;

    }

    /**
     * Removes a disconnected client.
     */
    public static void removeClient(String username) {

        if (username != null) {

            clients.remove(username);

            System.out.println("Active Clients : " + clients.size());

        }

    }

    /**
     * Returns true if username already exists.
     */
    public static boolean usernameExists(String username) {

        return clients.containsKey(username);

    }

    /**
     * Returns a client by username.
     */
    public static ClientHandler getClient(String username) {

        return clients.get(username);

    }

    /**
     * Broadcasts to everyone.
     */
    public static void broadcast(String message) {

        for (ClientHandler client : clients.values()) {

            client.sendMessage(message);

        }

    }

    /**
     * Broadcasts to everyone except sender.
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
     * Returns all usernames.
     */
    public static String getActiveUsers() {

        if (clients.isEmpty()) {

            return "No users are currently online.";

        }

        StringBuilder builder = new StringBuilder();

        builder.append("Online Users:\n");

        for (String username : clients.keySet()) {

            builder.append("• ")
                    .append(username)
                    .append("\n");

        }

        return builder.toString();

    }

    /**
     * Returns active user count.
     */
    public static int getClientCount() {

        return clients.size();

    }

    public static void main(String[] args) {

        new ChatServer().startServer();

    }

}