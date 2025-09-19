import java.net.*;

public class DaytimeUDPClient {
    public static void main(String[] args) throws Exception {
        String server = "localhost";
        int port = 1235;

        DatagramSocket socket = new DatagramSocket();
        byte[] buffer = "TIME".getBytes();

        DatagramPacket request = new DatagramPacket(buffer, buffer.length, InetAddress.getByName(server), port);
        socket.send(request);

        byte[] recvBuffer = new byte[1024];
        DatagramPacket response = new DatagramPacket(recvBuffer, recvBuffer.length);
        socket.receive(response);

        String reply = new String(response.getData(), 0, response.getLength());
        System.out.println("Server says: " + reply);
        socket.close();
    }
}
