# 💬 Real-Time Chat Application

A console-based **Real-Time Chat Application** developed in Java using **Socket Programming** and **Multithreading**. This application enables multiple clients to connect to a central server and exchange messages in real time. It demonstrates the implementation of client-server architecture, concurrent programming, and network communication concepts in Java.

---

## 🚀 Features

- 💬 Real-time communication between multiple clients
- 🌐 Client-Server architecture using Java Sockets
- 🧵 Multithreading for handling multiple clients simultaneously
- 👤 Username-based client identification
- 📢 Broadcast messaging
- 🟢 Join and leave notifications
- ❌ Graceful client disconnection
- 🖥️ Console-based interface
- ⚡ Lightweight and easy to run

---

## 🛠️ Technologies Used

- Java 21
- Socket Programming
- Multithreading
- Maven
- IntelliJ IDEA
- Git
- GitHub

---

## 📂 Project Structure

```
RealTimeChatApplication
│
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── shadowfox
│   │               └── chat
│   │                   ├── ChatServer.java
│   │                   ├── ChatClient.java
│   │                   ├── ClientHandler.java
│   │                   └── ChatLauncher.java
│
├── pom.xml
├── README.md
└── LEARNINGS.md
```

---

## ⚙️ How to Run

### Step 1: Start the Server

Run:

```
ChatServer.java
```

Output:

```
======================================
      SHADOWFOX CHAT SERVER
======================================
Server Started Successfully...
Waiting for clients...
```

---

### Step 2: Start the First Client

Run:

```
ChatClient.java
```

Enter username:

```
Vrushali
```

---

### Step 3: Start Another Client

Run another instance of **ChatClient.java**.

Example:

```
Rahul
```

---

### Step 4: Start Chatting

Example:

```
Vrushali : Hello Rahul!

Rahul : Hi Vrushali!
```

---

## 📸 Sample Output

```
==========================================
        SHADOWFOX CHAT SERVER
==========================================

Server Started Successfully...
Waiting for clients...

Vrushali Connected.
Rahul Connected.

[10:30:15] Vrushali : Hello Rahul!

[10:30:20] Rahul : Hi Vrushali!
```

---

## 🎯 Concepts Demonstrated

- Object-Oriented Programming (OOP)
- Java Networking
- Socket Programming
- ServerSocket & Socket
- Multithreading
- Client-Server Architecture
- Exception Handling
- Input/Output Streams

---

## 📈 Future Enhancements

- Private Messaging
- Online Users List
- Chat History
- GUI using JavaFX or Swing
- Database Integration
- File Sharing
- Emoji Support

---

## 👩‍💻 Developed By

**Vrushali Patil**

ShadowFox Java Development Internship

2026

---

## ⭐ If you like this project

Give this repository a ⭐ on GitHub.