package common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {

    public enum MessageType {
        PUBLIC,
        PRIVATE,
        SYSTEM
    }

    private String sender;
    private String receiver;
    private String content;
    private LocalDateTime timestamp;
    private MessageType messageType;

    public Message(String sender,
                   String receiver,
                   String content,
                   MessageType messageType) {

        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.messageType = messageType;
        this.timestamp = LocalDateTime.now();
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }

    /**
     * Returns formatted timestamp.
     */
    public String getFormattedTimestamp() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        return timestamp.format(formatter);

    }

    @Override
    public String toString() {

        switch (messageType) {

            case PRIVATE:

                return "[" +
                        getFormattedTimestamp() +
                        "] [PRIVATE] " +
                        sender +
                        " -> " +
                        receiver +
                        ": " +
                        content;

            case SYSTEM:

                return "[" +
                        getFormattedTimestamp() +
                        "] [SYSTEM] " +
                        content;

            default:

                return "[" +
                        getFormattedTimestamp() +
                        "] " +
                        sender +
                        ": " +
                        content;

        }

    }

}