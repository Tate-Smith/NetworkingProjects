import java.io.*;
import java.net.Socket;

public class ServerThread implements  Runnable{
    private Socket client;
    private final Server server;

    public ServerThread(Socket client, Server server) throws IOException {
        this.server = server;
        this.client = client;
    }

    @Override
    public void run() {
        try {
            // get which client number this is
            int clientNum = server.getClientNum();
            // print it out
            System.out.println("Client: " + clientNum + " at address: " + client.getInetAddress() + " has connected!");

            // setup input and output streams for the client
            // input: from the client
            // output: to the client
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(new OutputStreamWriter(client.getOutputStream()), true);

            // let the client know it is connected to the server
            out.println("Connected to server");

            // read in the info from the client and print it to the server screen
            // do this forever until /quit is recieved
            String message;
            while (!(message = in.readLine()).equalsIgnoreCase("/quit")) {
                // print out clients message
                System.out.println("Client " + clientNum + ": " + message);
                // then send the message back to the client
                out.println(message.repeat(2));
            }

            // close the socket to the client
            client.close();
            System.out.println("Client " + clientNum + ", connection closed.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}