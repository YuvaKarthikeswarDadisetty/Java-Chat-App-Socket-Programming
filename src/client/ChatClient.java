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
 * Phase 4 Features
 * ----------------
 * ✓ Connects to server
 * ✓ Separate receiver thread
 * ✓ Real-time broadcast support
 * ✓ Graceful disconnect
 * ✓ Detects server shutdown
 * -------------------------------------------------------
 */
public class ChatClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    private Socket socket;
    private BufferedReader serverReader;
    private PrintWriter writer;
    private BufferedReader keyboardReader;

    private volatile boolean running = true;

    /**
     * Starts the client.
     */
    public void startClient() {

        try {

            connectToServer();

            startReceiverThread();

            sendMessages();

        } catch (IOException exception) {

            System.out.println();
            System.out.println("Unable to connect to the server.");
            System.out.println(exception.getMessage());

        } finally {

            disconnect();

        }

    }

    /**
     * Connects to the chat server.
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

        System.out.println();
        System.out.println("===========================================");
        System.out.println(" Connected to Java Chat Server");
        System.out.println("===========================================");
        System.out.println();

    }

    /**
     * Receives messages from the server.
     */
    private void startReceiverThread() {

        Thread receiver = new Thread(() -> {

            try {

                String message;

                while ((message = serverReader.readLine()) != null) {

                    System.out.println(message);

                }

            } catch (IOException ignored) {

            } finally {

                if (running) {

                    System.out.println();
                    System.out.println("[INFO] Server disconnected.");

                    running = false;

                }

            }

        });

        receiver.setDaemon(true);
        receiver.start();

    }

    /**
     * Sends user messages to the server.
     */
    private void sendMessages() throws IOException {

        while (running) {

            String message = keyboardReader.readLine();

            if (message == null) {

                continue;

            }

            writer.println(message);

            if (message.equalsIgnoreCase("exit")) {

                running = false;

                break;

            }

        }

    }

    /**
     * Releases resources.
     */
    private void disconnect() {

        running = false;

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
        System.out.println("Disconnected from chat server.");

    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        ChatClient client = new ChatClient();

        client.startClient();

    }

}