# Architecture

## Overview

The **Java Socket Chat Application** follows a **Client–Server Architecture**, where a centralized server manages client connections and message distribution. Clients communicate with the server over TCP sockets, while the server handles multiple users concurrently using multithreading. This architecture ensures real-time communication, scalability, and separation of responsibilities between clients and the server.

---

## Client–Server Architecture

```text
                     +----------------------+
                     |      Chat Server     |
                     |----------------------|
                     |  ServerSocket        |
                     |  ClientHandler[]     |
                     |  Active Users        |
                     +----------+-----------+
                                |
         ---------------------------------------------
         |                    |                     |
+--------v--------+  +--------v--------+  +---------v--------+
| GUI Client      |  | GUI Client      |  | Console Client   |
| Alice           |  | Bob             |  | Charlie          |
+-----------------+  +-----------------+  +------------------+
```

**Architecture Components**

- **Server** – Accepts client connections and coordinates all communication.
- **ClientHandler** – Dedicated thread for each connected client.
- **GUI Client** – Swing-based desktop interface for chatting.
- **Console Client** – Command-line interface for testing and lightweight usage.
- **Common Package** – Shared classes used by both client and server.

---

## Package Architecture

```text
src
│
├── common
│   ├── ChatLogger.java
│   ├── Message.java
│   ├── MessageType.java
│   └── UserSession.java
│
├── server
│   ├── ChatServer.java
│   └── ClientHandler.java
│
├── client
│   ├── ChatClient.java
│   └── ServerListener.java
│
└── gui
    ├── ChatClientGUI.java
    ├── LoginFrame.java
    ├── ChatFrame.java
    └── GUIListener.java
```

---

## Component Responsibilities

| Component | Responsibility |
|----------|----------------|
| **ChatServer** | Listens for incoming client connections and manages active users. |
| **ClientHandler** | Handles communication with an individual client using a dedicated thread. |
| **ChatClient** | Console-based client that connects to the server and exchanges messages. |
| **ChatClientGUI** | Launches the Swing graphical interface. |
| **ChatFrame** | Displays chat messages, online users, and user controls. |
| **LoginFrame** | Collects username and establishes server connection. |
| **GUIListener / ServerListener** | Receives messages from the server asynchronously. |
| **Message** | Standard message object used for communication. |
| **MessageType** | Defines supported message categories. |
| **ChatLogger** | Records chat events and system logs. |

---

## Thread Model

Each client is served by an independent thread, allowing multiple users to communicate simultaneously without blocking other connections.

```text
                 ChatServer
                      │
      ┌───────────────┼────────────────┐
      │               │                │
      ▼               ▼                ▼
 ClientHandler   ClientHandler   ClientHandler
    (Alice)         (Bob)         (Charlie)
```

---

## Communication Flow

```text
User
   │
   ▼
GUI / Console Client
   │
   ▼
TCP Socket
   │
   ▼
Chat Server
   │
   ▼
ClientHandler
   │
   ├── Broadcast Message
   └── Private Message
   │
   ▼
Target Client(s)
```

---

## Sequence Flow

```text
Client
   │
Connect
   │
   ▼
Server
   │
Create ClientHandler
   │
Receive Message
   │
Broadcast / Private Route
   │
Deliver Message
   │
Other Clients
```

---

## Deployment Architecture

```text
+---------------------------+
|        Chat Server        |
|  Java Runtime Environment |
+-------------+-------------+
              |
      TCP/IP Network
              |
   -------------------------
   |           |           |
+--v--+     +--v--+     +--v--+
|GUI  |     |GUI  |     |CLI  |
|User1|     |User2|     |User3|
+-----+     +-----+     +-----+
```

---

## Design Decisions

- Client–Server architecture for centralized communication.
- TCP sockets for reliable message delivery.
- One thread per client to support concurrent communication.
- Separation of shared, server, client, and GUI components for maintainability.
- Java Swing for a lightweight desktop interface.
- Thread-safe collections to safely manage connected users.
- Modular package structure for easier testing and future enhancements.

---

## Advantages

- ✔ Supports multiple concurrent clients.
- ✔ Real-time communication using TCP sockets.
- ✔ Clean separation between server, client, GUI, and shared components.
- ✔ Thread-safe design for reliable concurrent execution.
- ✔ Easy to maintain and extend with additional features.
- ✔ Demonstrates Java Networking, Multithreading, OOP, and Swing GUI concepts in a single project.

---

**Architecture Summary**

The application adopts a modular client–server architecture with multithreaded request handling and a clear separation of concerns. This design provides reliable real-time messaging, maintainable code organization, and a strong foundation for future enhancements such as authentication, file sharing, encryption, and persistent message storage.