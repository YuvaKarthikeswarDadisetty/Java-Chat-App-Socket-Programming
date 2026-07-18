package common;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatLogger.java
 *
 * Phase 6 Features
 * ----------------
 * ✓ Timestamped logging
 * ✓ Console logging
 * ✓ File logging
 * ✓ Thread-safe logging
 * -------------------------------------------------------
 */
public final class ChatLogger {

    private static final String LOG_DIRECTORY = "logs";
    private static final String LOG_FILE = "logs/chat.log";

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    static {

        File directory = new File(LOG_DIRECTORY);

        if (!directory.exists()) {

            directory.mkdirs();

        }

    }

    /**
     * Log an informational message.
     */
    public static synchronized void info(String message) {

        log("INFO", message);

    }

    /**
     * Log a chat message.
     */
    public static synchronized void chat(String sender,
                                         String message) {

        log("CHAT", "[" + sender + "] " + message);

    }

    /**
     * Log an error.
     */
    public static synchronized void error(String message) {

        log("ERROR", message);

    }

    /**
     * Writes a formatted log entry.
     */
    private static void log(String level,
                            String message) {

        String timestamp =
                LocalDateTime.now().format(FORMATTER);

        String logEntry =
                "[" +
                timestamp +
                "] [" +
                level +
                "] " +
                message;

        System.out.println(logEntry);

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(LOG_FILE, true))) {

            writer.write(logEntry);
            writer.newLine();

        } catch (IOException exception) {

            System.err.println(
                    "Unable to write log file: "
                            + exception.getMessage());

        }

    }

    /**
     * Utility class.
     */
    private ChatLogger() {
    }

}