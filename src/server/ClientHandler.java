package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ClientHandler.java
 *
 * Phase 4 Features
 * ----------------
 * ✓ Username registration
 * ✓ Broadcast join notification
 * ✓ Broadcast chat messages
 * ✓ Broadcast leave notification
 * ✓ Send messages to client
 * ✓ Graceful disconnect
 * -------------------------------------------------------
 */
public class ClientHandler implements Runnable {

    private final Socket socket;

    private BufferedReader reader;
    private PrintWriter writer;

    private String username = "Guest";

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            initializeStreams();

            registerUser();

            ChatServer.broadcast(
                    "[SERVER] " + username + " has joined the chat.",
                    this);

            listenForMessages();

        } catch (IOException exception) {

            System.out.println("Connection Error : " + exception.getMessage());

        } finally {

            disconnect();

        }

    }

    /**
     * Initializes client input and output streams.
     */
    private void initializeStreams() throws IOException {

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(),
                true);

    }

    /**
     * Reads the username from the client.
     */
    private void registerUser() throws IOException {

        writer.println("======================================");
        writer.println(" Connected to Java Chat Server");
        writer.println("======================================");
        writer.println("Enter your username:");

        String input = reader.readLine();

        if (input != null && !input.trim().isEmpty()) {

            username = input.trim();

        }

        writer.println();
        writer.println("Welcome " + username + "!");
        writer.println("Type 'exit' to leave the chat.");
        writer.println();

        System.out.println("--------------------------------------");
        System.out.println("User Connected");
        System.out.println("Username : " + username);
        System.out.println("Address  : " + socket.getInetAddress());
        System.out.println("Port     : " + socket.getPort());
        System.out.println("--------------------------------------");

    }

    /**
     * Continuously reads messages from the client.
     */
    private void listenForMessages() throws IOException {

        String message;

        while ((message = reader.readLine()) != null) {

            message = message.trim();

            if (message.isEmpty()) {

                continue;

            }

            if (message.equalsIgnoreCase("exit")) {

                writer.println("Disconnecting...");

                break;

            }

            System.out.println("[" + username + "] " + message);

            ChatServer.broadcast(
                    "[" + username + "] " + message,
                    this);

        }

    }

    /**
     * Sends a message to this client.
     *
     * @param message Message to send
     */
    public void sendMessage(String message) {

        if (writer != null) {

            writer.println(message);

        }

    }

    /**
     * Returns the client's username.
     *
     * @return username
     */
    public String getUsername() {

        return username;

    }

    /**
     * Disconnects the client and releases resources.
     */
    private void disconnect() {

        ChatServer.removeClient(this);

        if (!"Guest".equals(username)) {

            ChatServer.broadcast(
                    "[SERVER] " + username + " has left the chat.",
                    this);

        }

        try {

            if (reader != null) {

                reader.close();

            }

        } catch (IOException ignored) {
        }

        if (writer != null) {

            writer.close();

        }

        try {

            if (socket != null && !socket.isClosed()) {

                socket.close();

            }

        } catch (IOException ignored) {
        }

        System.out.println("--------------------------------------");
        System.out.println(username + " disconnected.");
        System.out.println("--------------------------------------");

    }

}