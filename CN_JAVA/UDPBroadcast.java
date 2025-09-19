import java.net.*;

public class UDPBroadcast {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        socket.setBroadcast(true);

        byte[] buffer = "Hello Broadcast".getBytes();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, InetAddress.getByName("255.255.255.255"), 8888);
        socket.send(packet);
	System.out.println("Packets has been sent.");
        socket.close();
    }
}
