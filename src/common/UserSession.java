package common;

import java.net.Socket;
import java.time.LocalDateTime;

public class UserSession {

    private String username;
    private Socket socket;
    private LocalDateTime connectionTime;
    private boolean online;

    public UserSession(String username, Socket socket) {
        this.username = username;
        this.socket = socket;
        this.connectionTime = LocalDateTime.now();
        this.online = true;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public LocalDateTime getConnectionTime() {
        return connectionTime;
    }

    public void setConnectionTime(LocalDateTime connectionTime) {
        this.connectionTime = connectionTime;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    @Override
    public String toString() {
        return "UserSession{" +
                "username='" + username + '\'' +
                ", connectionTime=" + connectionTime +
                ", online=" + online +
                '}';
    }

}