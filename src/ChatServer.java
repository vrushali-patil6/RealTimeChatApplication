import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ChatServer {

    static ArrayList<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Chat Server Started...");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New Client Connected");

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                clients.add(clientHandler);

                Thread thread =
                        new Thread(clientHandler);

                thread.start();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}