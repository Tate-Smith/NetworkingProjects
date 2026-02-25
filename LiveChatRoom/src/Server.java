import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server {
    private final int PORT;
    private List<ConnectionHandler> threadPool;

    public Server(int PORT) {
        this.PORT = PORT;
        this.threadPool = new ArrayList<>();
    }

    private synchronized void addClient(ConnectionHandler client) {
        threadPool.add(client);
    }

    public synchronized final void removeClient(ConnectionHandler client) {
        threadPool.remove(client);
    }

    public synchronized final void broadcast(String message, ConnectionHandler client) {
        for (ConnectionHandler c : threadPool) {
            if (c != client && c.hasNickname()) {
                c.sendMessage(message);
            }
        }
    }

    public void run() {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Server listening on port: " + PORT);

            while (true) {
                Socket client = server.accept();

                // for every new client create a new connectionHandler
                ConnectionHandler handler = new ConnectionHandler(client, this);
                // add it to the thread Pool
                this.addClient(handler);
                // create a new thread for each client
                Thread.ofVirtual().start(handler::run);
            }
        } catch (IOException e) {
            System.err.println("Server failed to bind to port.");
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        new Server(6000).run();
    }
}
