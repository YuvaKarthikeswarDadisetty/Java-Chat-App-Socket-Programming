# User Guide

## Introduction

Welcome to the **Java Socket Chat Application**. This application enables multiple users to communicate in real-time over a network using **Java Socket Programming**, **TCP/IP**, **Multithreading**, and a **Java Swing GUI**. Both GUI and Console clients are supported, allowing users to connect to a centralized chat server and exchange public or private messages.

---

# System Requirements

- Java JDK 17 or later
- Visual Studio Code / IntelliJ IDEA / Eclipse
- Windows, Linux, or macOS
- TCP/IP Network

---

# Installation

1. Clone or download the project.

```bash
git clone https://github.com/yourusername/Java-Socket-Chat-Application.git
```

2. Open the project in your preferred Java IDE.

3. Ensure that Java 17 (or later) is installed and configured.

4. Build the project.

---

# Running the Server

1. Navigate to:

```
src/server/
```

2. Run:

```
ChatServer.java
```

3. The server will start listening on the default port:

```
Port: 5000
```

Wait until the message below appears:

```
Server started successfully...
Waiting for client connections...
```

---

# Running Clients

## GUI Client

Navigate to:

```
src/gui/
```

Run:

```
ChatClientGUI.java
```

Enter your username and click **Connect**.

---

## Console Client

Navigate to:

```
src/client/
```

Run:

```
ChatClient.java
```

Enter your username when prompted.

---

# Available Commands

| Command | Description |
|----------|-------------|
| `Hello Everyone` | Send a public message |
| `/users` | Display all online users |
| `/msg Bob Hello` | Send a private message to Bob |
| `/exit` | Disconnect from the chat server |

---

# Screenshots

Place application screenshots inside:

```
docs/screenshots/
```

Recommended screenshots:

```
login-screen.png
chat-window.png
multiple-clients.png
private-message.png
online-users.png
server-console.png
```

Example structure:

```
docs/
└── screenshots/
    ├── login-screen.png
    ├── chat-window.png
    ├── multiple-clients.png
    ├── private-message.png
    ├── online-users.png
    └── server-console.png
```

---

# Troubleshooting

### Server Not Starting

- Ensure the selected port is not already in use.
- Restart the application if necessary.

---

### Client Cannot Connect

- Verify that the server is running.
- Confirm the correct IP address and port are configured.
- Check firewall or antivirus settings if connections are blocked.

---

### Duplicate Username

- Choose a different username.
- Usernames must be unique for each connected client.

---

### Connection Lost

- Restart the client.
- Ensure the server is still running.
- Reconnect using the login screen.

---

# Frequently Asked Questions (FAQ)

### Can multiple users connect simultaneously?

Yes. Each client is handled by a dedicated thread, allowing multiple concurrent connections.

---

### Does the application support private messaging?

Yes. Use:

```
/msg <username> <message>
```

Example:

```
/msg Bob Hello Bob!
```

---

### How can I view online users?

Use the command:

```
/users
```

or view the Online Users panel in the GUI.

---

### Is chat history stored?

Version 1.0 supports basic logging. Persistent chat history and database storage can be added in future versions.

---

### Which client should I use?

- **GUI Client** – Recommended for everyday use.
- **Console Client** – Useful for testing and debugging.

---

# Best Practices

- Start the server before launching any clients.
- Use unique usernames for each client.
- Close the application using `/exit` to disconnect gracefully.
- Keep Java updated to the latest stable version.
- Review log files when diagnosing issues.
- Test with multiple clients to verify public and private messaging.
- Follow the project structure when extending the application with new features.

---

# User Guide Summary

The Java Socket Chat Application provides a simple and reliable real-time messaging platform using Java Socket Programming. By following this guide, users can install, run, and operate both GUI and Console clients while taking advantage of public messaging, private messaging, online user management, and multithreaded communication.