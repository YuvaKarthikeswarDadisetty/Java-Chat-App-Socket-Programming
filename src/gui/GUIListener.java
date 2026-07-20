package gui;

import javax.swing.SwingUtilities;
import java.io.BufferedReader;
import java.io.IOException;

public class GUIListener implements Runnable {

    private final BufferedReader serverReader;

    private final ChatFrame chatFrame;

    private volatile boolean running;

    public GUIListener(
            BufferedReader serverReader,
            ChatFrame chatFrame) {

        this.serverReader = serverReader;
        this.chatFrame = chatFrame;
        this.running = true;

    }

    @Override
    public void run() {

        try {

            String message;

            while (running &&
                    (message = serverReader.readLine()) != null) {

                processMessage(message);

            }

        }

        catch (IOException e) {

            if (running) {

                SwingUtilities.invokeLater(() -> {

                    chatFrame.appendMessage(
                            "[SYSTEM] Connection to server lost.");

                    chatFrame.setStatus(
                            "Disconnected");

                });

            }

        }

        finally {

            stop();

        }

    }

    /**
     * Process incoming server messages.
     */
    private void processMessage(String message) {

        SwingUtilities.invokeLater(() -> {

            /*
             * Future enhancement:
             * Detect server commands here.
             *
             * Example:
             * USERLIST:Alice,Bob,Charlie
             */

            if (message.startsWith("USERLIST:")) {

                updateUserList(message);

                return;

            }

            chatFrame.appendMessage(message);

        });

    }

    /**
     * Updates the online users list.
     *
     * Expected format:
     * USERLIST:Alice,Bob,Charlie
     */
    private void updateUserList(String message) {

        String data =
                message.substring("USERLIST:".length());

        String[] users =
                data.split(",");

        java.util.List<String> userList =
                java.util.Arrays.asList(users);

        chatFrame.updateOnlineUsers(userList);

    }

    /**
     * Stops the listener.
     */
    public void stop() {

        running = false;

        try {

            if (serverReader != null) {

                serverReader.close();

            }

        }

        catch (IOException ignored) {

        }

    }

}