package client;

import java.io.BufferedReader;
import java.io.IOException;

public class ServerListener implements Runnable {

    private final BufferedReader serverReader;

    private volatile boolean running;

    public ServerListener(BufferedReader serverReader) {

        this.serverReader = serverReader;
        this.running = true;

    }

    @Override
    public void run() {

        try {

            String message;

            while (running &&
                    (message = serverReader.readLine()) != null) {

                System.out.println(message);

            }

        }

        catch (IOException e) {

            if (running) {

                System.out.println(
                        "Connection to server lost.");

            }

        }

        finally {

            stop();

        }

    }

    /**
     * Stops the listener thread.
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