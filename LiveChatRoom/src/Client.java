import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private final int PORT;
    private String nickname;

    public Client(int PORT) {
        this.PORT = PORT;
    }

    public void run() {
        // connect to the server at the specified socket
        try (Socket client = new Socket("localhost", PORT)) {
            // get the input and output of the client
            try (BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()));
                 PrintWriter output = new PrintWriter(new OutputStreamWriter(client.getOutputStream()), true)) {
                Scanner user = new Scanner(System.in);

                // INITIAL HANDSHAKE TO GET CLIENT NAME

                // print out message from server and server asks for nickname
                // make sure server is still up
                String handshake = input.readLine();
                if (handshake == null) {
                    System.err.println("Lost connection to the server.");
                    System.exit(0);
                }
                System.out.println(handshake);

                // now get the users name
                this.nickname = user.nextLine();
                // send the nickname to the server
                output.println(nickname);
                handshake = input.readLine();
                // check to make sure server is still running
                if (handshake == null) {
                    System.err.println("Lost connection to the server.");
                    System.exit(0);
                }
                System.out.println(handshake);

                // create a new virtual thread for the client listener
                ClientListener listener = new ClientListener(client);
                Thread.ofVirtual().start(listener::run);

                // get continuous loop from the user and send it to the server
                String message;
                while (!(message = user.nextLine()).equalsIgnoreCase("/quit")) {
                    // the user can check what their current nickname is
                    if (message.equalsIgnoreCase("/whoami")) {
                        System.out.println(nickname);
                        continue;
                    }
                    // send user input
                    output.println(message);
                }

                // send user input one last time to notify the server of leaving
                output.println(message);

                client.close();
                user.close();
                System.out.println("Shutting down.....");

            } catch (IOException e) {
                System.err.println("Lost connection to the server.");
                System.exit(0);
            }
        } catch (IOException e) {
            System.err.println("Failed to connect: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Client(6000).run();
    }
}
