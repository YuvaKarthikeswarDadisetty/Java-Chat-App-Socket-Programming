# Design

## Overview

The **Java Socket Chat Application** is designed using **Object-Oriented Programming (OOP)** principles and follows a **modular client–server architecture**. The project separates networking, business logic, shared utilities, and graphical user interface into independent packages, making the code easier to understand, maintain, and extend. Each connected client communicates with the server through TCP sockets, while the server manages concurrent communication using dedicated threads.

---

## Software Design

The application is divided into four logical modules:

- **common** – Shared classes such as messages, user sessions, and logging utilities.
- **server** – Handles client connections, message routing, and server-side processing.
- **client** – Provides the console-based client implementation.
- **gui** – Implements the Swing-based graphical user interface.

This modular design improves code organization and reduces coupling between components.

---

## UML-Style Class Relationships

```text
                    +------------------+
                    |   ChatServer     |
                    +------------------+
                             |
                    Creates & Manages
                             |
                             ▼
                    +------------------+
                    | ClientHandler    |
                    +------------------+
                             |
                     Uses Message &
                     UserSession
                             |
             +---------------+---------------+
             |                               |
      +-------------+                 +---------------+
      | Message     |                 | UserSession   |
      +-------------+                 +---------------+
             |
      Uses MessageType
             |
      +---------------+
      | MessageType   |
      +---------------+

GUI Module
-----------

ChatClientGUI
      │
      ├── LoginFrame
      ├── ChatFrame
      └── GUIListener
```

---

## OOP Principles

The application follows core Object-Oriented Programming concepts:

- **Encapsulation** – Data and behavior are grouped within classes.
- **Abstraction** – Each class exposes only its required functionality.
- **Modularity** – Responsibilities are divided into separate packages.
- **Reusability** – Shared classes in the `common` package are reused by both client and server.
- **Maintainability** – Independent modules simplify debugging and future development.

---

## Message Flow

```text
User
   │
   ▼
GUI / Console Client
   │
   ▼
Message Object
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
Recipient Client(s)
```

---

## Threading Design

The server uses a **one-thread-per-client** model.

```text
                 ChatServer
                      │
      ┌───────────────┼────────────────┐
      ▼               ▼                ▼
 ClientHandler   ClientHandler   ClientHandler
    (Alice)         (Bob)         (Charlie)
```

Each connected client is handled independently, allowing multiple users to communicate simultaneously without blocking one another.

---

## GUI Design

The Swing interface consists of four primary components:

| Class | Purpose |
|-------|---------|
| **ChatClientGUI** | Launches the application |
| **LoginFrame** | Accepts username and connects to the server |
| **ChatFrame** | Displays messages and online users |
| **GUIListener** | Receives server messages and updates the interface |

The GUI is updated safely using Swing's Event Dispatch Thread (EDT).

---

## Error Handling

The application includes basic error handling for common scenarios:

- Invalid or duplicate usernames
- Server unavailable
- Lost network connection
- Invalid commands
- Unexpected client disconnection
- Graceful server shutdown
- Resource cleanup using `try-with-resources`

---

## Data Structures

The project uses efficient Java collections for managing data.

| Data Structure | Purpose |
|---------------|---------|
| ConcurrentHashMap | Store active users safely across threads |
| CopyOnWriteArrayList | Maintain connected clients |
| ArrayList | Temporary collections and user lists |
| String | Message serialization and communication |

These thread-safe collections help avoid concurrency issues in a multi-client environment.

---

## Algorithms

The application relies on simple and efficient algorithms:

- **Connection Handling** – Accept incoming socket connections.
- **Broadcast Algorithm** – Send public messages to all connected clients.
- **Private Message Routing** – Deliver messages only to the specified recipient.
- **Username Validation** – Prevent duplicate usernames.
- **User Management** – Add and remove active users dynamically.

---

## Future Extensibility

The modular architecture makes it easy to introduce new features without major changes to the existing codebase.

Possible enhancements include:

- User authentication and login system
- Database integration for message history
- End-to-end message encryption
- File and image sharing
- Group chat rooms
- Emoji support
- Typing indicators
- Voice and video communication
- Dark mode interface
- Cloud deployment and REST API integration

---

## Design Summary

The Java Socket Chat Application follows a clean, modular, and object-oriented design. The combination of client–server architecture, multithreading, Swing GUI, and reusable shared components results in a maintainable and scalable application that effectively demonstrates Java Networking, OOP, concurrent programming, and desktop application development.