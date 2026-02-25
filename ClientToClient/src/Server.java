import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {
    private static final int PORT = 6000;
    private int clientNum = 1;

    public Server() throws IOException {
        // create the server socket
        ServerSocket server = new ServerSocket(PORT);
        System.out.println("Server now listening on port: " + PORT);

        // continuously loop looking for new clients
        while (true) {
            Socket client = server.accept();

            // create a new thread for every client
            ServerThread serverThread = new ServerThread(client, this);
            Thread thread = new Thread(serverThread);
            thread.start();
        }
    }

    public int getClientNum() {
        return clientNum++;
    }

    public static void main(String[] args) {
        try {
            new Server();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
