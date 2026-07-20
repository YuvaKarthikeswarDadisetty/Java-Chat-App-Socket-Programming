# 💬 Java Socket Chat Application

<p align="center">

![Java](https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=java)
![Socket Programming](https://img.shields.io/badge/Socket-Programming-blue?style=for-the-badge)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-green?style=for-the-badge)
![Multithreading](https://img.shields.io/badge/Multithreading-Concurrency-red?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-1.0-success?style=for-the-badge)

</p>

---

# 📌 Project Overview

Java Socket Chat Application is a **multi-client desktop chat system** developed using **Java Socket Programming**, **TCP/IP**, **Multithreading**, and **Java Swing GUI**.

The application allows multiple users to communicate simultaneously through a centralized server while supporting:

- Public Messaging
- Private Messaging
- Multiple Concurrent Clients
- User Management
- Online User Tracking
- Console Client
- Swing GUI Client
- Chat Logging

This project demonstrates the practical implementation of **Computer Networks**, **Java Networking**, **Multithreading**, **Object-Oriented Programming**, and **Desktop GUI Development**.

---

# ✨ Features

## Networking

- ✅ Multi-client TCP Server
- ✅ Client-Server Architecture
- ✅ Real-time Communication
- ✅ Socket Programming
- ✅ Graceful Client Connection Handling

---

## Chat Features

- ✅ Public Chat
- ✅ Private Messaging
- ✅ Username Validation
- ✅ Duplicate Username Detection
- ✅ Online Users List
- ✅ Join Notifications
- ✅ Leave Notifications

---

## GUI Features

- ✅ Java Swing Interface
- ✅ Login Screen
- ✅ Chat Window
- ✅ Online Users Panel
- ✅ Status Bar
- ✅ Responsive Message Area
- ✅ Auto Scroll

---

## Programming Concepts

- ✅ Object-Oriented Programming
- ✅ Multithreading
- ✅ Runnable Interface
- ✅ Thread-safe Collections
- ✅ Resource Management
- ✅ Exception Handling
- ✅ Logging

---

# 🏗️ Project Architecture

```
                         +----------------------+
                         |      Chat Server     |
                         |----------------------|
                         |  ServerSocket        |
                         |  ClientHandler[]     |
                         |  Active Users        |
                         +----------+-----------+
                                    |
          -----------------------------------------------------
          |                      |                           |
          |                      |                           |
+---------v---------+   +--------v---------+     +-----------v--------+
| GUI Client        |   | GUI Client       |     | Console Client     |
| Alice             |   | Bob              |     | Charlie            |
+-------------------+   +------------------+     +--------------------+
```

---

# 📂 Project Structure

```
Java-Socket-Chat-Application
│
├── docs/
│
├── logs/
│
├── src/
│   │
│   ├── common/
│   │     ├── ChatLogger.java
│   │     ├── Message.java
│   │     ├── MessageType.java
│   │     └── UserSession.java
│   │
│   ├── server/
│   │     ├── ChatServer.java
│   │     └── ClientHandler.java
│   │
│   ├── client/
│   │     ├── ChatClient.java
│   │     └── ServerListener.java
│   │
│   └── gui/
│         ├── ChatClientGUI.java
│         ├── ChatFrame.java
│         ├── LoginFrame.java
│         └── GUIListener.java
│
├── README.md
└── .gitignore
```

---

# ⚙️ Technologies Used

| Technology | Purpose |
|------------|----------|
| Java | Core Programming |
| Java Socket API | Networking |
| TCP/IP | Communication |
| Java Swing | Desktop GUI |
| Multithreading | Concurrent Clients |
| Collections Framework | Client Management |
| File Handling | Chat Logging |

---

# 🚀 How to Run

## Step 1

Clone the repository

```bash
git clone https://github.com/YuvaKarthikeswarDadisetty/Java-Chat-App-Socket-Programming.git
```

---

## Step 2

Open the project in:

- IntelliJ IDEA
- Eclipse
- VS Code

---

## Step 3

Run the Server

```
server
   └── ChatServer.java
```

Server starts on:

```
Port : 5000
```

---

## Step 4

Run Clients

GUI Client

```
gui
   └── ChatClientGUI.java
```

OR

Console Client

```
client
   └── ChatClient.java
```

Run multiple client instances to test concurrent communication.

---

# 💬 Available Commands

## Public Chat

Simply type a message

```
Hello Everyone
```

---

## Online Users

```
/users
```

---

## Private Message

```
/msg Bob Hello Bob
```

---

## Exit Chat

```
/exit
```

---

# 📸 Screenshots

## Login Window

```
screenshots/
```

---

## Chat Window

```
screenshots/chat-window.png
```

---

## Multiple Clients

```
screenshots/multiple-clients.png
```

---

## Private Messaging

```
screenshots/private-message.png
```

---

## Server Console

```
screenshots/server-console.png
```

---

# 🔄 Project Workflow

```
Client
     │
     ▼
Socket Connection
     │
     ▼
Chat Server
     │
     ▼
ClientHandler Thread
     │
     ▼
Broadcast / Private Message
     │
     ▼
Other Connected Clients
```

---

# 🧵 Multithreading Model

```
                ChatServer
                     │
     ┌───────────────┼────────────────┐
     │               │                │
     ▼               ▼                ▼
ClientHandler   ClientHandler   ClientHandler
     │               │                │
  Alice           Bob          Charlie
```

Each connected client is handled by an independent thread, enabling simultaneous communication.

---

# 📖 Learning Outcomes

This project helped in understanding:

- Java Socket Programming
- TCP/IP Communication
- Client-Server Architecture
- Java Swing GUI Development
- Thread Synchronization
- Runnable Interface
- Concurrent Programming
- Exception Handling
- File Handling
- Java Collections Framework
- Object-Oriented Programming
- Resource Management

---

# 📈 Future Enhancements

- Authentication System
- Database Integration
- Message Encryption
- Emoji Support
- File Sharing
- Chat Rooms
- Typing Indicator
- Voice Messages
- Dark Theme
- Message History

---

# 🎯 Version

Current Release

```
Version 1.0
```

Status

```
Stable
```

---

# 👨‍💻 Author

**Yuva Karthikeswar Dadisetty**

Electronics & Communication Engineering Graduate

Passionate about

- Artificial Intelligence
- Software Development
- Java Development
- Machine Learning
- Data Science

---

# ⭐ Support

If you found this project helpful,

please ⭐ Star this repository and share your feedback.


<p align="center">

Made with ❤️ using Java, Socket Programming & Swing

</p>