# 💬 Real-Time Chat Application

A multi-client real-time chat application built using **Java Socket Programming** and **Multithreading**.

This project demonstrates how clients can communicate with each other through a central server using TCP sockets. Messages are instantly broadcast to all connected users, simulating a simple chat room environment.

---

## 🚀 Features

✅ Real-Time Communication

✅ Client-Server Architecture

✅ Multiple Clients Supported

✅ Message Broadcasting

✅ Multithreading with Runnable Interface

✅ Socket Programming in Java

✅ Lightweight and Console-Based

---

## 🏗️ Project Architecture

```text
Client 1
   │
   │
   ▼
┌─────────────┐
│ Chat Server │
└─────────────┘
   ▲
   │
   │
Client 2
```

The server listens for incoming connections and creates a dedicated thread for every connected client.

---

## 📂 Project Structure

```text
RealTimeChatApplication
│
├── README.md
│
└── src
    ├── ChatServer.java
    ├── ChatClient.java
    └── ClientHandler.java
```

---

## ⚙️ Technologies Used

- Java
- Socket Programming
- Multithreading
- IntelliJ IDEA
- Git & GitHub

---

## ▶️ How to Run

### Step 1

Run:

```text
ChatServer.java
```

Output:

```text
Chat Server Started...
```

### Step 2

Run:

```text
ChatClient.java
```

Output:

```text
Connected to Chat Server
```

### Step 3

Run another instance of:

```text
ChatClient.java
```

### Step 4

Start chatting!

Example:

```text
Client 1:
Hello Everyone!

Client 2:
Hello Everyone!
```

---

## 📸 Sample Output

### Server

```text
Chat Server Started...
New Client Connected
New Client Connected
```

### Client

```text
Connected to Chat Server

Hello Everyone!
```

---

## 🎯 Learning Outcomes

Through this project I learned:

- Java Networking
- TCP Socket Communication
- Client-Server Architecture
- Multithreading
- Concurrent Client Handling
- Real-Time Data Exchange

---

## 👩‍💻 Author

**Vrushali Patil**

