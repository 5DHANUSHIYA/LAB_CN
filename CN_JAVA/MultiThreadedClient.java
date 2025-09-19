import java.io.*;
import java.net.*;

public class MultiThreadedClient {
    public static void main(String[] args) {
        try {
            // Connect to server running on localhost, port 5000
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // Input from user
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            // Output stream to server
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Input stream from server
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Separate thread for receiving messages from server
            Thread receiveThread = new Thread(() -> {
                String serverMsg;
                try {
                    while ((serverMsg = in.readLine()) != null) {
                        System.out.println("Server: " + serverMsg);
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed by server.");
                }
            });
            receiveThread.start();

            // Main thread: send messages to server
            String msg;
            while ((msg = userInput.readLine()) != null) {
                out.println(msg);
                if (msg.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
