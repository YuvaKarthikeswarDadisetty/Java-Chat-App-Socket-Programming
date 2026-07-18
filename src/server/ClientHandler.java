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
 * Phase 8.5
 *
 * Responsibilities
 * ----------------
 * ✓ Initialize socket streams
 * ✓ Delegate registration
 * ✓ Automatically join Lobby
 * ✓ Send chat history
 * ✓ Read incoming messages
 * ✓ Delegate commands
 * ✓ Delegate cleanup
 * -------------------------------------------------------
 */
public class ClientHandler implements Runnable {

    /**
     * Client socket.
     */
    private final Socket socket;

    /**
     * Input stream.
     */
    private BufferedReader reader;

    /**
     * Output stream.
     */
    private PrintWriter writer;

    /**
     * Client username.
     */
    private String username;

    /**
     * Current chat room.
     */
    private ChatRoom currentRoom;

    /**
     * Constructor.
     *
     * @param socket Client socket
     */
    public ClientHandler(Socket socket) {

        this.socket = socket;

    }

    @Override
    public void run() {

        try {

            initializeStreams();

            /*
             * Register client.
             */
            if (!ClientRegistration.register(this)) {

                return;

            }

            /*
             * Automatically join Lobby.
             */
            ChatRoomManager.joinRoom(
                    this,
                    ChatRoomManager.DEFAULT_ROOM);

            /*
             * Send previous messages.
             */
            HistoryService.sendHistory(this);

            /*
             * Start listening.
             */
            listenForMessages();

        } catch (IOException exception) {

            System.out.println(
                    "Connection Error : "
                            + exception.getMessage());

        } finally {

            ConnectionManager.disconnect(this);

        }

    }

    /**
     * Initializes client streams.
     */
    private void initializeStreams()
            throws IOException {

        reader =
                new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()));

        writer =
                new PrintWriter(
                        socket.getOutputStream(),
                        true);

    }

    /**
     * Reads messages continuously.
     */
    private void listenForMessages()
            throws IOException {

        String input;

        while ((input = reader.readLine()) != null) {

            input = input.trim();

            if (input.isEmpty()) {

                continue;

            }

            /*
             * Exit command.
             */
            if (input.equalsIgnoreCase("exit")) {

                writer.println(
                        "Disconnecting...");

                break;

            }

            /*
             * Delegate processing.
             */
            CommandProcessor.process(
                    this,
                    input);

        }

    }

    /**
     * Sends a message to this client.
     *
     * @param message Message
     */
    public void sendMessage(String message) {

        if (writer != null) {

            writer.println(message);

        }

    }

    /**
     * Returns socket.
     *
     * @return Socket
     */
    public Socket getSocket() {

        return socket;

    }

    /**
     * Returns reader.
     *
     * @return BufferedReader
     */
    public BufferedReader getReader() {

        return reader;

    }

    /**
     * Returns writer.
     *
     * @return PrintWriter
     */
    public PrintWriter getWriter() {

        return writer;

    }

    /**
     * Returns username.
     *
     * @return Username
     */
    public String getUsername() {

        return username;

    }

    /**
     * Sets username.
     *
     * @param username Username
     */
    public void setUsername(String username) {

        this.username = username;

    }

    /**
     * Returns current room.
     *
     * @return ChatRoom
     */
    public ChatRoom getCurrentRoom() {

        return currentRoom;

    }

    /**
     * Sets current room.
     *
     * @param currentRoom Chat room
     */
    public void setCurrentRoom(ChatRoom currentRoom) {

        this.currentRoom = currentRoom;

    }

}