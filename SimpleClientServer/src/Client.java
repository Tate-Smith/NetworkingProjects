import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 6000)) {
            System.out.println("Connected to server on port: 6000");
            // get input from the user
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            String line;
            // output to the server
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());
            while (!(line = input.readLine()).equalsIgnoreCase("Quit")) {
                output.writeUTF(line);
            }
            // after the client quits
            System.out.println("Client has quit");
            output.close();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
