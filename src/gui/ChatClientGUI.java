package gui;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClientGUI {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    private Socket socket;

    private BufferedReader reader;

    private PrintWriter writer;

    private LoginFrame loginFrame;

    private ChatFrame chatFrame;

    private GUIListener listener;

    private Thread listenerThread;

    /**
     * Starts the GUI application.
     */
    public void start() {

        SwingUtilities.invokeLater(() -> {

            loginFrame = new LoginFrame(this);

            loginFrame.setVisible(true);

        });

    }

public boolean connect(String username) {

    try {

        socket = new Socket(SERVER_HOST, SERVER_PORT);

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(
                socket.getOutputStream(), true);

        // Send username
        writer.println(username);

        // Create chat window FIRST
        loginFrame.dispose();

        chatFrame = new ChatFrame(this, username);

        chatFrame.setVisible(true);

        chatFrame.appendMessage("[SYSTEM] Connected to server.");

        chatFrame.setStatus("Connected");

        // Now start listener
        listener = new GUIListener(reader, chatFrame);

        listenerThread = new Thread(listener);

        listenerThread.start();

        return true;

    } catch (IOException e) {

        JOptionPane.showMessageDialog(
                loginFrame,
                "Unable to connect to server.\n\n" + e.getMessage(),
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);

        close();

        return false;
    }

}

    /**
     * Sends a message to the server.
     */
    public void sendMessage(String message) {

        if (writer == null) {
            return;
        }

        writer.println(message);

        if (message.equalsIgnoreCase("/exit")) {

            close();

        }

    }

    /**
     * Close all resources.
     */
    public void close() {

        try {

            if (listener != null) {

                listener.stop();

            }

            if (writer != null) {

                writer.close();

            }

            if (reader != null) {

                reader.close();

            }

            if (socket != null &&
                    !socket.isClosed()) {

                socket.close();

            }

            if (chatFrame != null) {

                chatFrame.setStatus(
                        "Disconnected");

            }

        }

        catch (IOException ignored) {

        }

    }

    /**
     * Entry point.
     */
    public static void main(String[] args) {

        ChatClientGUI app =
                new ChatClientGUI();

        app.start();

    }

}