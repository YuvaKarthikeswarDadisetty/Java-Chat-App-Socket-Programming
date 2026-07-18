package server;

import java.util.List;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * HistoryService.java
 *
 * Sends recent public chat history to newly connected users.
 *
 * Responsibilities
 * ----------------
 * ✓ Retrieve chat history
 * ✓ Send history to new client
 * ✓ Keep ClientHandler clean
 * -------------------------------------------------------
 */
public final class HistoryService {

    /**
     * Sends the recent chat history to a client.
     *
     * @param client Newly connected client
     */
    public static void sendHistory(ClientHandler client) {

        List<String> history = ChatHistory.getHistory();

        if (history.isEmpty()) {

            client.sendMessage("");
            client.sendMessage("----------- Chat History -----------");
            client.sendMessage("No previous messages.");
            client.sendMessage("------------------------------------");
            client.sendMessage("");

            return;
        }

        client.sendMessage("");
        client.sendMessage("=========== Recent Chat ===========");

        for (String message : history) {
            client.sendMessage(message);
        }

        client.sendMessage("===================================");
        client.sendMessage("");

    }

    /**
     * Utility class.
     */
    private HistoryService() {
    }

}