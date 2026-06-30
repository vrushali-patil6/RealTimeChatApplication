package com.shadowfox.chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("      SHADOWFOX CHAT SERVER");
        System.out.println("======================================");
        System.out.println("Server Started Successfully...");
        System.out.println("Waiting for clients...\n");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected: "
                        + socket.getInetAddress());

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                Thread thread = new Thread(clientHandler);

                thread.start();

            }

        } catch (IOException e) {

            System.out.println("Server Error : " + e.getMessage());

        }

    }
}