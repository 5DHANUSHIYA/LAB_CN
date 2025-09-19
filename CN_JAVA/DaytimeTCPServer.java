import java.io.*;
import java.net.*;
import java.util.Date;

public class DaytimeTCPServer {
    public static void main(String[] args) {
        int port = 1234;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("TCP Daytime Server started on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                out.println("Current Date & Time: " + new Date());
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
