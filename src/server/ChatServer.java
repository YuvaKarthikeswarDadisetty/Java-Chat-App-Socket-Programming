package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * ---------------------------------------------------------
 * Project : Chat App with Socket Programming
 * File    : ChatServer.java
 * Author  : Yuva Karthikeswar
 *
 * Description:
 * Main server class responsible for:
 * 1. Starting the chat server
 * 2. Listening on a TCP port
 * 3. Accepting client connections
 * 4. Creating a dedicated ClientHandler thread
 * ---------------------------------------------------------
 */

public class ChatServer {

    // Default server port
    public static final int PORT = 5000;

    // Server socket reference
    private ServerSocket serverSocket;

    /**
     * Starts the chat server.
     */
    public void startServer() {

        try {

            serverSocket = new ServerSocket(PORT);

            System.out.println("==================================================");
            System.out.println("        JAVA CHAT SERVER STARTED SUCCESSFULLY      ");
            System.out.println("==================================================");
            System.out.println("Listening on Port : " + PORT);
            System.out.println("Waiting for clients...");
            System.out.println("Press CTRL + C to stop the server.");
            System.out.println("==================================================");

            // Keep accepting clients forever
            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println();
                System.out.println("----------------------------------------------");
                System.out.println("New Client Connected");
                System.out.println("IP Address : " + clientSocket.getInetAddress());
                System.out.println("Port       : " + clientSocket.getPort());
                System.out.println("----------------------------------------------");

                /*
                 * Create a separate thread for every connected client.
                 */
                ClientHandler clientHandler = new ClientHandler(clientSocket);

                Thread clientThread = new Thread(clientHandler);

                clientThread.start();
            }

        } catch (IOException e) {

            System.out.println();
            System.out.println("Server Error : " + e.getMessage());

        } finally {

            stopServer();
        }
    }

    /**
     * Stops the server safely.
     */
    public void stopServer() {

        try {

            if (serverSocket != null && !serverSocket.isClosed()) {

                serverSocket.close();

                System.out.println();
                System.out.println("=================================");
                System.out.println("Server Stopped Successfully.");
                System.out.println("=================================");
            }

        } catch (IOException e) {

            System.out.println("Error while closing server : " + e.getMessage());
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