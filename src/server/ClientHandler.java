package server;

import common.Message;
import common.UserSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket socket;

    private BufferedReader reader;

    private PrintWriter writer;

    private String username;

    private UserSession session;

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

            ChatServer.broadcastSystemMessage(
                    username + " joined the chat.");

            String input;

            while ((input = reader.readLine()) != null) {

                input = input.trim();

                if (input.isEmpty()) {
                    continue;
                }

                if (input.equalsIgnoreCase("/exit")) {
                    break;
                }

                if (input.equalsIgnoreCase("/users")) {

                    sendOnlineUsers();

                    continue;
                }

                if (input.startsWith("/msg ")) {

                    processPrivateMessage(input);

                    continue;
                }

                processPublicMessage(input);

            }

        } catch (IOException e) {

            System.out.println(
                    "Connection Lost : "
                            + e.getMessage());

        } finally {

            disconnect();

        }

    }

    /**
     * Initializes input/output streams.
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
     * Reads and validates username.
     */
    private boolean registerUser() throws IOException {

        writer.println("Enter Username:");

        username = reader.readLine();

        if (username == null) {
            return false;
        }

        username = username.trim();

        if (username.isEmpty()) {

            writer.println(
                    "Username cannot be empty.");

            return false;

        }

        if (!ChatServer.registerUsername(username)) {

            writer.println(
                    "Username already exists.");

            return false;

        }

        session =
                new UserSession(
                        username,
                        socket);

        writer.println(
                "Welcome " + username + "!");

        return true;

    }

    /**
     * Processes a public message.
     */
    private void processPublicMessage(String text) {

        Message message =
                new Message(
                        username,
                        null,
                        text,
                        Message.MessageType.PUBLIC);

        ChatServer.broadcast(
                message.toString());

    }

    /**
     * Processes private message.
     */
    private void processPrivateMessage(String command) {

        String[] parts =
                command.split(" ", 3);

        if (parts.length < 3) {

            writer.println(
                    "Usage: /msg <username> <message>");

            return;

        }

        String receiver =
                parts[1];

        String message =
                parts[2];

        boolean success =
                ChatServer.sendPrivateMessage(
                        username,
                        receiver,
                        message);

        if (success) {

            writer.println(
                    "[Private -> "
                            + receiver
                            + "] "
                            + message);

        } else {

            writer.println(
                    "User not found.");

        }

    }

    /**
     * Sends online users.
     */
    private void sendOnlineUsers() {

        writer.println();

        writer.println("========== ONLINE USERS ==========");

        for (String user :
                ChatServer.getActiveUsers()) {

            writer.println(user);

        }

        writer.println("===============================");

    }

    /**
     * Sends message to this client.
     */
    public void sendMessage(String message) {

        if (writer != null) {

            writer.println(message);

        }

    }

    /**
     * Returns username.
     */
    public String getUsername() {

        return username;

    }

    /**
     * Disconnects client safely.
     */
    private void disconnect() {

        if (username != null) {

            ChatServer.unregisterUsername(
                    username);

            ChatServer.broadcastSystemMessage(
                    username + " left the chat.");

        }

        ChatServer.removeClient(this);

        if (session != null) {

            session.setOnline(false);

        }

        try {

            if (reader != null) {

                reader.close();

            }

            if (writer != null) {

                writer.close();

            }

            if (socket != null &&
                    !socket.isClosed()) {

                socket.close();

            }

        } catch (IOException e) {

            System.out.println(
                    "Close Error : "
                            + e.getMessage());

        }

    }

}