package server;

import java.io.IOException;
import java.net.Socket;

/**
 * ---------------------------------------------------------
 * Project : Chat App with Socket Programming
 * File    : ClientHandler.java
 * Author  : Yuva Karthikeswar
 *
 * Description:
 * Handles one connected client.
 * In Phase 2 this class simply reports connection information.
 *
 * Later phases will add:
 * - Username support
 * - Sending messages
 * - Receiving messages
 * - Broadcasting
 * - Private messaging
 * - Chat logging
 * ---------------------------------------------------------
 */

public class ClientHandler implements Runnable {

    // Socket for the connected client
    private final Socket clientSocket;

    /**
     * Constructor
     *
     * @param clientSocket Connected client socket
     */
    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    /**
     * Executes in a separate thread.
     */
    @Override
    public void run() {

        try {

            System.out.println("----------------------------------------------");
            System.out.println("Client Handler Thread Started");
            System.out.println("Thread Name : " + Thread.currentThread().getName());
            System.out.println("Client IP   : " + clientSocket.getInetAddress());
            System.out.println("Client Port : " + clientSocket.getPort());
            System.out.println("----------------------------------------------");

            /*
             * Phase 2:
             * We only demonstrate that every client
             * receives its own thread.
             *
             * Messaging functionality will be added
             * in Phase 3.
             */

        } catch (Exception e) {

            System.out.println("Client Handler Error : " + e.getMessage());

        } finally {

            disconnectClient();
        }
    }

    /**
     * Closes the client socket safely.
     */
    private void disconnectClient() {

        try {

            if (clientSocket != null && !clientSocket.isClosed()) {

                clientSocket.close();

                System.out.println("----------------------------------------------");
                System.out.println("Client Disconnected");
                System.out.println("Port : " + clientSocket.getPort());
                System.out.println("----------------------------------------------");
            }

        } catch (IOException e) {

            System.out.println("Error Closing Client Socket : " + e.getMessage());
        }
    }
}