import java.io.*;
import java.net.*;

public class DaytimeTCPClient {
    public static void main(String[] args) {
        String server = "localhost"; // or IP address
        int port = 1234;

        try (Socket socket = new Socket(server, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            String response = in.readLine();
            System.out.println("Server says: " + response);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
