package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatServer.java
 *
 * Phase 4 Features
 * ----------------
 * ✓ Multi-client server
 * ✓ Thread-safe client collection
 * ✓ Broadcast support
 * ✓ Client registration
 * ✓ Client removal
 * ✓ Join/Leave notifications
 * -------------------------------------------------------
 */
public class ChatServer {

    private static final int PORT = 5000;

    /**
     * Thread-safe collection of all connected clients.
     */
    private static final Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    /**
     * Starts the server.
     */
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
                System.out.println("New client connected:");
                System.out.println(socket.getInetAddress() + ":" + socket.getPort());

                ClientHandler clientHandler = new ClientHandler(socket);

                addClient(clientHandler);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }

        } catch (IOException exception) {

            System.out.println("Server Error : " + exception.getMessage());

        }

    }

    /**
     * Registers a connected client.
     */
    public static void addClient(ClientHandler clientHandler) {

        clients.add(clientHandler);

        System.out.println("Active Clients : " + clients.size());

    }

    /**
     * Removes a disconnected client.
     */
    public static void removeClient(ClientHandler clientHandler) {

        clients.remove(clientHandler);

        System.out.println("Active Clients : " + clients.size());

    }

    /**
     * Broadcasts a message to every connected client.
     *
     * @param message Message to send
     */
    public static void broadcast(String message) {

        for (ClientHandler client : clients) {

            client.sendMessage(message);

        }

    }

    /**
     * Broadcasts a message to every client except the sender.
     *
     * @param message Message to send
     * @param sender  Client who sent the message
     */
    public static void broadcast(String message, ClientHandler sender) {

        for (ClientHandler client : clients) {

            if (client != sender) {

                client.sendMessage(message);

            }

        }

    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        ChatServer server = new ChatServer();

        server.startServer();

    }

}