package com.shadowfox.chat;

import java.io.*;
import java.net.Socket;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ClientHandler implements Runnable {

    public static ArrayList<ClientHandler> clients = new ArrayList<>();

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket socket) {

        try {

            this.socket = socket;

            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            username = reader.readLine();

            clients.add(this);

            broadcast(
                    "[" + getTime() + "] "
                            + username
                            + " joined the chat."
            );

            System.out.println(username + " Connected.");

        }

        catch (IOException e) {

            closeEverything();

        }

    }

    @Override
    public void run() {

        String message;

        while (socket.isConnected()) {

            try {

                message = reader.readLine();

                if (message == null) {

                    break;

                }

                if (message.equalsIgnoreCase("exit")) {

                    break;

                }

                broadcast(
                        "[" + getTime() + "] "
                                + username
                                + " : "
                                + message
                );

            }

            catch (IOException e) {

                break;

            }

        }

        closeEverything();

    }

    public void broadcast(String message) {

        for (ClientHandler client : clients) {

            client.writer.println(message);

        }

    }

    public void closeEverything() {

        try {

            clients.remove(this);

            broadcast(
                    "[" + getTime() + "] "
                            + username
                            + " left the chat."
            );

            if (reader != null)
                reader.close();

            if (writer != null)
                writer.close();

            if (socket != null)
                socket.close();

            System.out.println(username + " Disconnected.");

        }

        catch (IOException ignored) {

        }

    }

    private String getTime() {

        return LocalTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

    }

}