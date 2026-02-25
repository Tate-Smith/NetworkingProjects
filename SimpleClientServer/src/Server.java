import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(6000)) {
            System.out.println("Server starting on Port: 6000...");

            // get the connection
            Socket client = server.accept();
            System.out.println("Connected to client: " + client.getInetAddress());

            // get the input from the user
            DataInputStream input = new DataInputStream(client.getInputStream());
            String line;
            while (!(line = input.readUTF()).equalsIgnoreCase("Quit Server")) {
                System.out.println(line);
            }

            // after the client quits shut down the server
            System.out.println("Server shutting down :(");
            input.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
