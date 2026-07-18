package common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * Message.java
 *
 * Represents a chat message exchanged between clients.
 *
 * Phase 6 Features
 * ----------------
 * ✓ Public messages
 * ✓ Private messages
 * ✓ System messages
 * ✓ Timestamp support
 * ✓ Immutable message model
 * -------------------------------------------------------
 */
public class Message {

    /**
     * Supported message types.
     */
    public enum Type {

        PUBLIC,
        PRIVATE,
        SYSTEM

    }

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Type type;
    private final String sender;
    private final String receiver;
    private final String content;
    private final LocalDateTime timestamp;

    /**
     * Creates a new message.
     *
     * @param type      Message type
     * @param sender    Sender username
     * @param receiver  Receiver username (null for public/system)
     * @param content   Message content
     */
    public Message(Type type,
                   String sender,
                   String receiver,
                   String content) {

        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now();

    }

    /**
     * Factory method for public messages.
     */
    public static Message publicMessage(String sender,
                                        String content) {

        return new Message(
                Type.PUBLIC,
                sender,
                null,
                content);

    }

    /**
     * Factory method for private messages.
     */
    public static Message privateMessage(String sender,
                                         String receiver,
                                         String content) {

        return new Message(
                Type.PRIVATE,
                sender,
                receiver,
                content);

    }

    /**
     * Factory method for system messages.
     */
    public static Message systemMessage(String content) {

        return new Message(
                Type.SYSTEM,
                "SERVER",
                null,
                content);

    }

    public Type getType() {

        return type;

    }

    public String getSender() {

        return sender;

    }

    public String getReceiver() {

        return receiver;

    }

    public String getContent() {

        return content;

    }

    public LocalDateTime getTimestamp() {

        return timestamp;

    }

    /**
     * Returns formatted timestamp.
     */
    public String getFormattedTimestamp() {

        return timestamp.format(FORMATTER);

    }

    /**
     * Returns a display-friendly message.
     */
    public String toDisplayString() {

        switch (type) {

            case SYSTEM:

                return "[" +
                        getFormattedTimestamp() +
                        "] [SERVER] " +
                        content;

            case PRIVATE:

                return "[" +
                        getFormattedTimestamp() +
                        "] [Private] " +
                        sender +
                        " -> " +
                        receiver +
                        ": " +
                        content;

            case PUBLIC:

            default:

                return "[" +
                        getFormattedTimestamp() +
                        "] [" +
                        sender +
                        "] " +
                        content;

        }

    }

    @Override
    public String toString() {

        return "Message{" +
                "type=" + type +
                ", sender='" + sender + '\'' +
                ", receiver='" + receiver + '\'' +
                ", content='" + content + '\'' +
                ", timestamp=" + getFormattedTimestamp() +
                '}';

    }

}