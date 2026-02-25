import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private static final int PORT = 6000;

    public Client() throws IOException {
        // connect to the server
        Socket socket = new Socket("localhost", PORT);
        System.out.println("Connected to server.");

        // setup input and output streams for the client
        // input: from the server
        // output: to the server
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
        Scanner scanner = new Scanner(System.in);

        // print a message from the server
        System.out.println("Server: " + in.readLine());

        // while the message isn't equal to quit loop forever
        String message;
        while (!(message = scanner.nextLine()).equalsIgnoreCase("/quit")) {
            // send the clients message to the server
            out.println(message);
            // print the line received from the server
            System.out.println(in.readLine());
        }
        // once exited send a quit message to the server
        out.println("/quit");

        // close the socket
        socket.close();
        System.out.println("Port " + PORT + " closed.");
    }

    public static void main (String[] args) {
        try {
            new Client(); // run the client
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
