package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatClient.java
 *
 * Phase 3 Features
 * ----------------
 * ✓ Connects to Chat Server
 * ✓ Separate receiving thread
 * ✓ Reads keyboard input
 * ✓ Sends messages continuously
 * ✓ Graceful disconnect
 *
 * Upcoming Phases
 * ---------------
 * • Broadcast messaging
 * • Private messaging
 * • Active users
 * • Chat history
 * -------------------------------------------------------
 */
public class ChatClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    private Socket socket;
    private BufferedReader serverReader;
    private PrintWriter writer;
    private BufferedReader keyboardReader;

    /**
     * Starts the client.
     */
    public void startClient() {

        try {

            System.out.println("========================================");
            System.out.println("        JAVA CHAT CLIENT");
            System.out.println("========================================");

            connectToServer();

            startReceiverThread();

            sendMessages();

        } catch (IOException exception) {

            System.out.println("Connection Error : " + exception.getMessage());

        } finally {

            disconnect();

        }

    }

    /**
     * Connect to server.
     */
    private void connectToServer() throws IOException {

        socket = new Socket(SERVER_HOST, SERVER_PORT);

        serverReader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(),
                true);

        keyboardReader = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.println("Connected to server successfully.");
        System.out.println();

    }

    /**
     * Separate thread that continuously
     * receives messages from the server.
     */
    private void startReceiverThread() {

        Thread receiverThread = new Thread(() -> {

            try {

                String message;

                while ((message = serverReader.readLine()) != null) {

                    System.out.println(message);

                }

            } catch (IOException ignored) {

            }

        });

        receiverThread.setDaemon(true);
        receiverThread.start();

    }

    /**
     * Reads keyboard input and sends
     * messages to server.
     */
    private void sendMessages() throws IOException {

        String message;

        while (true) {

            message = keyboardReader.readLine();

            if (message == null) {

                continue;

            }

            writer.println(message);

            if (message.equalsIgnoreCase("exit")) {

                break;

            }

        }

    }

    /**
     * Close all resources.
     */
    private void disconnect() {

        try {

            if (keyboardReader != null) {

                keyboardReader.close();

            }

        } catch (IOException ignored) {
        }

        try {

            if (serverReader != null) {

                serverReader.close();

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

        System.out.println();
        System.out.println("Disconnected from server.");

    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        ChatClient client = new ChatClient();

        client.startClient();

    }

}