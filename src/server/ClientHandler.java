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
 * Phase 5 Features
 * ----------------
 * ✓ Unique username validation
 * ✓ Client registration
 * ✓ Command delegation
 * ✓ Broadcast join/leave messages
 * ✓ Graceful disconnect
 * -------------------------------------------------------
 */
public class ClientHandler implements Runnable {

    private final Socket socket;

    private BufferedReader reader;
    private PrintWriter writer;

    private String username;
    private boolean registered = false;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            initializeStreams();

            if (!registerUser()) {
                return;
            }

            ChatServer.broadcast(
                    "[SERVER] " + username + " joined the chat.",
                    this);

            listenForMessages();

        } catch (IOException exception) {

            System.out.println("Connection Error : "
                    + exception.getMessage());

        } finally {

            disconnect();

        }

    }

    /**
     * Initialize socket streams.
     */
    private void initializeStreams() throws IOException {

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(),
                true);

    }

    /**
     * Register a unique username.
     */
    private boolean registerUser() throws IOException {

        writer.println("====================================");
        writer.println(" Welcome to Java Chat Server");
        writer.println("====================================");

        while (true) {

            writer.println("Enter username:");

            String input = reader.readLine();

            if (input == null) {
                return false;
            }

            input = input.trim();

            if (input.isEmpty()) {

                writer.println(
                        "[SERVER] Username cannot be empty.");

                continue;

            }

            if (ChatServer.registerClient(input, this)) {

                username = input;
                registered = true;

                writer.println();
                writer.println("Welcome " + username + "!");
                writer.println("Type /users");
                writer.println("Type /msg <user> <message>");
                writer.println("Type exit to disconnect.");
                writer.println();

                System.out.println(
                        username + " connected.");

                return true;

            }

            writer.println(
                    "[SERVER] Username already exists.");
            writer.println(
                    "Please choose another username.");
        }

    }

    /**
     * Read client messages continuously.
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

            CommandProcessor.process(this, message);

        }

    }

    /**
     * Send message to this client.
     */
    public void sendMessage(String message) {

        if (writer != null) {

            writer.println(message);

        }

    }

    /**
     * Username getter.
     */
    public String getUsername() {

        return username;

    }

    /**
     * Disconnect client.
     */
    private void disconnect() {

        if (registered) {

            ChatServer.removeClient(username);

            ChatServer.broadcast(
                    "[SERVER] " + username + " left the chat.",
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

            if (socket != null &&
                    !socket.isClosed()) {

                socket.close();
            }

        } catch (IOException ignored) {
        }

        if (username != null) {

            System.out.println(
                    username + " disconnected.");

        }

    }

}