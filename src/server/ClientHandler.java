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
 * Phase 7.4
 *
 * Responsibilities
 * ----------------
 * ✓ Initialize socket streams
 * ✓ Delegate registration
 * ✓ Send chat history
 * ✓ Read incoming messages
 * ✓ Delegate commands
 * ✓ Delegate cleanup
 * -------------------------------------------------------
 */
public class ClientHandler implements Runnable {

    private final Socket socket;

    private BufferedReader reader;
    private PrintWriter writer;

    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            initializeStreams();

            if (!ClientRegistration.register(this)) {
                return;
            }

            HistoryService.sendHistory(this);

            listenForMessages();

        } catch (IOException exception) {

            System.out.println(
                    "Connection Error: "
                            + exception.getMessage());

        } finally {

            ConnectionManager.disconnect(this);

        }

    }

    /**
     * Initializes socket streams.
     */
    private void initializeStreams() throws IOException {

        reader = new BufferedReader(
                new InputStreamReader(
                        socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(),
                true);

    }

    /**
     * Reads client messages continuously.
     */
    private void listenForMessages() throws IOException {

        String input;

        while ((input = reader.readLine()) != null) {

            input = input.trim();

            if (input.isEmpty()) {
                continue;
            }

            if (input.equalsIgnoreCase("exit")) {

                writer.println("Disconnecting...");

                break;
            }

            CommandProcessor.process(
                    this,
                    input);

        }

    }

    /**
     * Sends a message to this client.
     */
    public void sendMessage(String message) {

        if (writer != null) {
            writer.println(message);
        }

    }

    /**
     * Returns client's socket.
     */
    public Socket getSocket() {
        return socket;
    }

    /**
     * Returns input reader.
     */
    public BufferedReader getReader() {
        return reader;
    }

    /**
     * Returns output writer.
     */
    public PrintWriter getWriter() {
        return writer;
    }

    /**
     * Returns username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets username after successful registration.
     */
    public void setUsername(String username) {
        this.username = username;
    }

}