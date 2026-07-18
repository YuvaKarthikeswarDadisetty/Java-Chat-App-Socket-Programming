package server;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * ChatRoom.java
 *
 * Represents a chat room.
 * -------------------------------------------------------
 */
public class ChatRoom {

    private final String name;

    private final Set<ClientHandler> members =
            ConcurrentHashMap.newKeySet();

    public ChatRoom(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addMember(ClientHandler client) {
        members.add(client);
    }

    public void removeMember(ClientHandler client) {
        members.remove(client);
    }

    public boolean contains(ClientHandler client) {
        return members.contains(client);
    }

    public Set<ClientHandler> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    public int size() {
        return members.size();
    }

}