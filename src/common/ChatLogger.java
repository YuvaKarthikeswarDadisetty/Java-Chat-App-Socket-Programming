package common;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatLogger {

    private static final String LOG_DIRECTORY = "logs";
    private static final String LOG_FILE = "logs/chat-history.txt";

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Writes a message to the chat log.
     */
    public static synchronized void log(String message) {

        createLogDirectory();

        String timestamp = LocalDateTime.now().format(FORMATTER);

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(LOG_FILE, true))) {

            writer.write("[" + timestamp + "] " + message);
            writer.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Logging Error: " + e.getMessage());

        }

    }

    /**
     * Creates the logs directory if it does not exist.
     */
    private static void createLogDirectory() {

        File directory = new File(LOG_DIRECTORY);

        if (!directory.exists()) {

            directory.mkdirs();

        }

    }

}