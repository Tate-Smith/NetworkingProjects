/*
This class acts as the listener thread of a client constantly listening for any
incoming input from the server
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientListener {
    private final Socket client;

    public ClientListener(Socket client) {
        this.client = client;
    }

    public void run() {
        try (BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
            String line;
            // loop until the client disconnects
            while ((line = input.readLine()) != null) {
                // listen infinitely for the client
                System.out.println(line);
            }

            System.err.println("Server has shutdown.");
            try { client.close(); } catch (IOException ignored) {}
            System.exit(0);

        } catch (IOException e) {
            if (!client.isClosed()) {
                System.err.println("Lost connection to the server.");
                try { client.close(); } catch (IOException ignored) {}
            }
        }
    }
}
