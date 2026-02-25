import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        // create the client on a random port
        try {
            DatagramSocket client = new DatagramSocket();

            Scanner input = new Scanner(System.in);
            byte[] buffer = null;
            InetAddress ip = InetAddress.getLocalHost();

            // while the user does not say quit
            while (true) {
                String line = input.nextLine();
                // if the user says quit break the loop
                if (line.equalsIgnoreCase("quit")) break;
                buffer = line.getBytes();

                // create the packet
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, ip, 6000);

                // send the data
                client.send(packet);
            }

            client.close();
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
