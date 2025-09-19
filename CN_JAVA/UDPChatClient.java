import java.io.IOException;
import java.net.*;

public class UDPChatClient {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress serverAddress = InetAddress.getByName("localhost");
        int port = 12345;

        String message = "Hello from Client!";
        DatagramPacket packet = new DatagramPacket(
            message.getBytes(),
            message.length(),
            serverAddress,
            port
        );

        socket.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket response = new DatagramPacket(buffer, buffer.length);
        socket.receive(response);

        System.out.println("Server says: " + new String(response.getData()).trim());
        socket.close();
    }
}
