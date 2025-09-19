import java.net.*;
import java.util.Date;

public class DaytimeUDPServer {
    public static void main(String[] args) throws Exception {
        int port = 1235;
        DatagramSocket socket = new DatagramSocket(port);
        System.out.println("UDP Daytime Server started on port " + port);

        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);

            String time = "Current Date & Time: " + new Date();
            byte[] data = time.getBytes();

            DatagramPacket response = new DatagramPacket(
                data, data.length, request.getAddress(), request.getPort()
            );
            socket.send(response);
        }
    }
}
