package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import common.ChatLogger;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ClientRegistration.java
 *
 * Handles username registration for newly connected clients.
 *
 * Responsibilities
 * ----------------
 * ✓ Ask username
 * ✓ Validate username
 * ✓ Ensure username uniqueness
 * ✓ Register client
 * ✓ Send welcome message
 * -------------------------------------------------------
 */
public final class ClientRegistration {

    /**
     * Registers a client with a unique username.
     *
     * @param client ClientHandler instance
     * @return true if registration succeeds
     * @throws IOException if socket communication fails
     */
    public static boolean register(ClientHandler client)
            throws IOException {

        BufferedReader reader = client.getReader();
        PrintWriter writer = client.getWriter();

        writer.println("======================================");
        writer.println(" Welcome to Java Chat Server");
        writer.println("======================================");

        while (true) {

            writer.println("Enter username:");

            String username = reader.readLine();

            if (username == null) {

                return false;

            }

            username = username.trim();

            if (username.isEmpty()) {

                writer.println(
                        "[SERVER] Username cannot be empty.");

                continue;

            }

            if (ChatServer.usernameExists(username)) {

                writer.println(
                        "[SERVER] Username already exists.");

                continue;

            }

            if (!ChatServer.registerClient(username, client)) {

                writer.println(
                        "[SERVER] Registration failed.");

                continue;

            }

            client.setUsername(username);

            writer.println();
            writer.println("Welcome " + username + "!");
            writer.println("--------------------------------------");
            writer.println("Available Commands");
            writer.println("--------------------------------------");
            writer.println("/users");
            writer.println("/msg <username> <message>");
            writer.println("exit");
            writer.println("--------------------------------------");
            writer.println();

            ChatLogger.info(
                    username + " connected.");

            MessageService.system(
                    username + " joined the chat.");

            return true;

        }

    }

    /**
     * Utility class.
     */
    private ClientRegistration() {
    }

}