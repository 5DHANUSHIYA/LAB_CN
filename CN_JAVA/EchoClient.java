import java.io.*;
import java.net.*;

public class EchoClient {
    public static void main(String[] args) {
        String serverIP = "localhost"; // Or IP address of the server machine
        int port = 12345;

        try (Socket socket = new Socket(serverIP, port);
             BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Connected to server. Type messages (type 'bye' to quit):");

            String userInput;
            while ((userInput = input.readLine()) != null) {
                out.println(userInput);
                String response = in.readLine();
                System.out.println("Server: " + response);
                if ("bye".equalsIgnoreCase(userInput)) break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
