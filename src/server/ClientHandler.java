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
 * Handles communication for one connected client.
 *
 * Phase 3 Features
 * ----------------
 * ✓ One thread per client
 * ✓ Input stream
 * ✓ Output stream
 * ✓ Username registration
 * ✓ Continuous message reading
 * ✓ Graceful disconnect
 *
 * Upcoming Phases
 * ---------------
 * • Broadcast messaging
 * • Private messaging
 * • Active users
 * • Chat logging
 * -------------------------------------------------------
 */
public class ClientHandler implements Runnable {

    private final Socket socket;

    private BufferedReader reader;
    private PrintWriter writer;

    private String username;

    /**
     * Constructor
     *
     * @param socket Connected client socket
     */
    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    /**
     * Main execution method.
     */
    @Override
    public void run() {

        try {

            initializeStreams();

            registerUser();

            listenForMessages();

        } catch (IOException exception) {

            System.out.println("Connection Error : " + exception.getMessage());

        } finally {

            disconnect();
        }

    }

    /**
     * Initializes input and output streams.
     */
    private void initializeStreams() throws IOException {

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(),
                true);

    }

    /**
     * Reads username from client.
     */
    private void registerUser() throws IOException {

        writer.println();
        writer.println("======================================");
        writer.println(" Connected to Java Chat Server");
        writer.println("======================================");
        writer.println("Enter your username:");

        username = reader.readLine();

        if (username == null || username.trim().isEmpty()) {

            username = "Guest";

        }

        username = username.trim();

        System.out.println("--------------------------------------");
        System.out.println("User Connected");
        System.out.println("Username : " + username);
        System.out.println("IP       : " + socket.getInetAddress());
        System.out.println("Port     : " + socket.getPort());
        System.out.println("--------------------------------------");

        writer.println();
        writer.println("Welcome " + username + "!");
        writer.println("Type 'exit' to disconnect.");
        writer.println();

    }

    /**
     * Continuously reads messages from client.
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

            /*
             * Phase 4
             * --------
             * Broadcast message to all connected users.
             */

        }

    }

    /**
     * Closes all resources.
     */
    private void disconnect() {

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