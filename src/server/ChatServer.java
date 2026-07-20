package server;

import common.ChatLogger;
import common.Message;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatServer {

    private static final int PORT = 5000;

    /*
     * Stores all connected clients.
     */
    private static final List<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    /*
     * Stores usernames for quick duplicate checking.
     */
    private static final Set<String> activeUsers =
            ConcurrentHashMap.newKeySet();

    /*
     * Server socket reference.
     */
    private ServerSocket serverSocket;

    /**
     * Starts the chat server.
     */
    public void startServer() {

        System.out.println("==========================================");
        System.out.println("      JAVA SOCKET CHAT SERVER");
        System.out.println("==========================================");
        System.out.println("Listening on Port : " + PORT);
        System.out.println("Waiting for clients...");
        System.out.println("==========================================");

        try {

            serverSocket = new ServerSocket(PORT);

            while (!serverSocket.isClosed()) {

                Socket socket = serverSocket.accept();

                System.out.println(
                        "New Connection : "
                                + socket.getInetAddress().getHostAddress());

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                clients.add(clientHandler);

                Thread thread =
                        new Thread(clientHandler);

                thread.start();

            }

        } catch (IOException e) {

            System.out.println(
                    "Server Error : "
                            + e.getMessage());

        } finally {

            stopServer();

        }

    }

    /**
     * Broadcasts a public chat message.
     */
    public static void broadcast(String message) {

        for (ClientHandler client : clients) {

            client.sendMessage(message);

        }

        ChatLogger.log(message);

    }

    /**
     * Broadcasts a system message.
     */
    public static void broadcastSystemMessage(String message) {

        Message systemMessage = new Message(
                "SERVER",
                null,
                message,
                Message.MessageType.SYSTEM);

        broadcast(systemMessage.toString());

    }

    /**
     * Sends a private message.
     */
    public static boolean sendPrivateMessage(
            String sender,
            String receiver,
            String message) {

        Message privateMessage =
                new Message(
                        sender,
                        receiver,
                        message,
                        Message.MessageType.PRIVATE);

        for (ClientHandler client : clients) {

            if (client.getUsername() != null &&
                    client.getUsername().equalsIgnoreCase(receiver)) {

                client.sendMessage(privateMessage.toString());

                ChatLogger.log(privateMessage.toString());

                return true;

            }

        }

        return false;

    }

    /**
     * Removes a disconnected client.
     */
    public static void removeClient(ClientHandler client) {

        clients.remove(client);

        if (client.getUsername() != null) {

            activeUsers.remove(client.getUsername());

        }

    }

    /**
     * Registers username.
     */
    public static boolean registerUsername(String username) {

        return activeUsers.add(username);

    }

    /**
     * Removes username.
     */
    public static void unregisterUsername(String username) {

        if (username != null) {

            activeUsers.remove(username);

        }

    }

    /**
     * Checks username availability.
     */
    public static boolean usernameExists(String username) {

        return activeUsers.contains(username);

    }

    /**
     * Returns active users.
     */
    public static Set<String> getActiveUsers() {

        return activeUsers;

    }

    /**
     * Returns connected clients.
     */
    public static List<ClientHandler> getClients() {

        return clients;

    }

    /**
     * Returns current client count.
     */
    public static int getClientCount() {

        return clients.size();

    }

    /**
     * Stops server gracefully.
     */
    public void stopServer() {

        try {

            for (ClientHandler client : clients) {

                client.sendMessage(
                        "Server is shutting down...");

            }

            clients.clear();

            activeUsers.clear();

            if (serverSocket != null &&
                    !serverSocket.isClosed()) {

                serverSocket.close();

            }

            System.out.println("Server Stopped.");

        } catch (IOException e) {

            System.out.println(
                    "Shutdown Error : "
                            + e.getMessage());

        }

    }

    /**
     * Application Entry Point.
     */
    public static void main(String[] args) {

        ChatServer server =
                new ChatServer();

        Runtime.getRuntime().addShutdownHook(
                new Thread(server::stopServer));

        server.startServer();

    }

}