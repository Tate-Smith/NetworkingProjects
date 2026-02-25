import java.io.*;
import java.net.Socket;

public class ConnectionHandler {
    private Socket client;
    private Server server;
    private String nickname;
    private PrintWriter output;

    public ConnectionHandler(Socket client, Server server) {
        this.client = client;
        this.server = server;
    }

    public boolean hasNickname() {
        return nickname != null;
    }

    public void sendMessage(String message) {
        this.output.println(message);
    }

    public void run() {
        System.out.println("Client connected: " + client.getInetAddress());

        // get the input & output streams of the client
        try {
            this.output = new PrintWriter(new OutputStreamWriter(client.getOutputStream()), true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()))) {

            // tell the client they are connected and ask for their name
            output.println("[SERVER]: Connected to server! what is your name?");
            this.nickname = input.readLine();
            output.println("[SERVER]: Hi " + nickname + "!");
            this.server.broadcast("Client: ["  + nickname + "] has joined!.", this);

            // now make an infinite loop reading messages from the client
            String message;
            while (((message = input.readLine()) != null && !message.equalsIgnoreCase("/Quit"))) {
                // print out the users input
                System.out.println("[CLIENT " + nickname + "]: " + message);
                // broadcast the message to the other clients on the server
                this.server.broadcast("[" + nickname + "]: " + message, this);
            }

            // in case the client quits unexpectedly and has no nickname
            if (message == null && nickname == null) {
                // print the info to the server and broadcast to the other users
                System.out.println("Client: has quit.");
                this.server.broadcast("[Unknown Client]: has quit.", this);
            }
            // in case the client quits unexpectedly and has a nickname
            else if (message == null)  {
                System.out.println("Client: " + nickname + " has quit unexpectedly.");
                this.server.broadcast("[" + nickname + "]: has quit unexpectedly.", this);
            }
            else {
                System.out.println(nickname + " has left!");
                this.server.broadcast("[" + nickname + "]: has left!", this);
            }
            server.removeClient(this);
            client.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            output.close();
        }
    }
}
