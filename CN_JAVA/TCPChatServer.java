import java.io.*;
import java.net.*;

public class TCPChatServer {
    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("TCP Chat Server started...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String messageFromClient, messageToClient;

            while (true) {
                messageFromClient = input.readLine();
                if (messageFromClient == null || messageFromClient.equalsIgnoreCase("bye")) break;
                System.out.println("Client: " + messageFromClient);

                System.out.print("Server: ");
                messageToClient = console.readLine();
                output.println(messageToClient);
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
