package common;

/**
 * Represents all supported message types
 * exchanged between the server and clients.
 */
public enum MessageType {

    /**
     * Public chat message.
     */
    CHAT,

    /**
     * Private message.
     */
    PRIVATE,

    /**
     * Server notifications.
     */
    SYSTEM,

    /**
     * Online user list.
     */
    USERLIST,

    /**
     * User status updates.
     */
    STATUS,

    /**
     * Error messages.
     */
    ERROR,

    /**
     * Typing indicator.
     */
    TYPING

}