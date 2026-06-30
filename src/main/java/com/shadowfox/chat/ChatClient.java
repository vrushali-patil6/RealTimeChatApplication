package com.shadowfox.chat;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;

    public ChatClient(Socket socket, String username) {

        try {

            this.socket = socket;
            this.username = username;

            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

        }

        catch (IOException e) {

            closeEverything();

        }

    }

    public void sendMessage() {

        try {

            writer.println(username);

            Scanner scanner = new Scanner(System.in);

            while (socket.isConnected()) {

                String message = scanner.nextLine();

                writer.println(message);

                if (message.equalsIgnoreCase("exit")) {

                    closeEverything();
                    break;

                }

            }

        }

        catch (Exception e) {

            closeEverything();

        }

    }

    public void listenForMessage() {

        new Thread(() -> {

            String message;

            while (socket.isConnected()) {

                try {

                    message = reader.readLine();

                    if (message == null)
                        break;

                    System.out.println(message);

                }

                catch (IOException e) {

                    closeEverything();
                    break;

                }

            }

        }).start();

    }

    public void closeEverything() {

        try {

            if (reader != null)
                reader.close();

            if (writer != null)
                writer.close();

            if (socket != null)
                socket.close();

        }

        catch (IOException ignored) {

        }

    }

    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in);

            System.out.println("======================================");
            System.out.println("       SHADOWFOX CHAT CLIENT");
            System.out.println("======================================");

            System.out.print("Enter Username : ");

            String username = scanner.nextLine();

            Socket socket = new Socket("localhost", 5000);

            ChatClient client = new ChatClient(socket, username);

            client.listenForMessage();

            client.sendMessage();

        }

        catch (IOException e) {

            System.out.println("Unable to connect to server.");

        }

    }

}