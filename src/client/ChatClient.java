package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    private Socket socket;
    private BufferedReader serverReader;
    private PrintWriter writer;
    private BufferedReader keyboardReader;

    /**
     * Connects to the chat server.
     */
    public void startClient() {

        try {

            System.out.println("======================================");
            System.out.println("      JAVA SOCKET CHAT CLIENT");
            System.out.println("======================================");

            socket = new Socket(
                    SERVER_ADDRESS,
                    SERVER_PORT);

            System.out.println(
                    "Connected to server at "
                            + SERVER_ADDRESS
                            + ":"
                            + SERVER_PORT);

            serverReader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            keyboardReader = new BufferedReader(
                    new InputStreamReader(
                            System.in));

            /*
             * Start listener thread
             */
            ServerListener listener =
                    new ServerListener(
                            serverReader);

            Thread listenerThread =
                    new Thread(listener);

            listenerThread.start();

            /*
             * Read username
             */
            System.out.print("Enter Username: ");

            String username =
                    keyboardReader.readLine();

            writer.println(username);

            System.out.println();
            System.out.println("======================================");
            System.out.println("Commands:");
            System.out.println("/users");
            System.out.println("/msg <username> <message>");
            System.out.println("/exit");
            System.out.println("======================================");

            /*
             * Chat loop
             */
            while (true) {

                String message =
                        keyboardReader.readLine();

                if (message == null) {
                    break;
                }

                message = message.trim();

                if (message.isEmpty()) {
                    continue;
                }

                writer.println(message);

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

            }

        }

        catch (IOException e) {

            System.out.println(
                    "Connection Error : "
                            + e.getMessage());

        }

        finally {

            closeClient();

        }

    }

    /**
     * Close all resources.
     */
    private void closeClient() {

        try {

            if (keyboardReader != null) {

                keyboardReader.close();

            }

            if (serverReader != null) {

                serverReader.close();

            }

            if (writer != null) {

                writer.close();

            }

            if (socket != null &&
                    !socket.isClosed()) {

                socket.close();

            }

            System.out.println(
                    "Disconnected from server.");

        }

        catch (IOException e) {

            System.out.println(
                    "Close Error : "
                            + e.getMessage());

        }

    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {

        ChatClient client =
                new ChatClient();

        client.startClient();

    }

}