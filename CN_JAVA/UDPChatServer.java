import java.io.IOException;
import java.net.*;

public class UDPChatServer {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(12345);
        System.out.println("Server started. Waiting for client...");

        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        socket.receive(packet);
        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println("Client says: " + msg);

        // Send reply back
        String reply = "Hello from Server!";
        DatagramPacket response = new DatagramPacket(
                reply.getBytes(),
                reply.length(),
                packet.getAddress(),
                packet.getPort()
        );
        socket.send(response);

        socket.close();
    }
}

