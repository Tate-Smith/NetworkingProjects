import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Server {
    public static void main(String[] args) {
        try {
            // set the server to listening on port 600
            DatagramSocket server = new DatagramSocket(6000);
            System.out.println("Server listening on port 6000...");
            // set up how the packets are to be received
            byte[] receiver = new byte[10000];
            DatagramPacket packet = null;

            // while the user hasn't quit
            while (true) {
                // create the data packet
                packet = new DatagramPacket(receiver, receiver.length);
                // get the packet
                server.receive(packet);
                System.out.println("Server: Packet received");

                // get the packet info
                String data = converter(receiver).toString();
                if (data.equalsIgnoreCase("Exit")) break;
                System.out.println("Client: " + data);

                // clear the bytes
                receiver = new byte[10000];
            }
            server.close();
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static StringBuilder converter(byte[] bytes) {
        if (bytes == null) return null;
        StringBuilder str = new StringBuilder();
        int i = 0;
        while (bytes[i] != 0) {
            str.append((char) bytes[i]);
            i++;
        }
        return str;
    }
}
