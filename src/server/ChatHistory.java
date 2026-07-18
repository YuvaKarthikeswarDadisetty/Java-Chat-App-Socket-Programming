package server;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatHistory.java
 *
 * Stores recent public chat messages.
 *
 * Phase 7 Features
 * ----------------
 * ✓ Thread-safe
 * ✓ Keeps last 50 messages
 * ✓ Read-only history access
 * -------------------------------------------------------
 */
public final class ChatHistory {

    /**
     * Maximum number of stored messages.
     */
    private static final int MAX_HISTORY = 50;

    /**
     * Chat history list.
     */
    private static final List<String> HISTORY =
            new ArrayList<>();

    /**
     * Adds a message to history.
     *
     * @param message Message to store
     */
    public static synchronized void addMessage(String message) {

        HISTORY.add(message);

        if (HISTORY.size() > MAX_HISTORY) {

            HISTORY.remove(0);

        }

    }

    /**
     * Returns all stored messages.
     *
     * @return Read-only chat history
     */
    public static synchronized List<String> getHistory() {

        return Collections.unmodifiableList(
                new ArrayList<>(HISTORY));

    }

    /**
     * Clears history.
     */
    public static synchronized void clear() {

        HISTORY.clear();

    }

    /**
     * Returns history size.
     */
    public static synchronized int size() {

        return HISTORY.size();

    }

    /**
     * Utility class.
     */
    private ChatHistory() {
    }

}