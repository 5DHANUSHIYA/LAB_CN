import java.io.*;
import java.net.*;

public class TCPChatClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(host, port)) {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);

            String messageFromUser, messageFromServer;

            while (true) {
                System.out.print("Client: ");
                messageFromUser = input.readLine();
                toServer.println(messageFromUser);

                if (messageFromUser.equalsIgnoreCase("bye")) break;

                messageFromServer = fromServer.readLine();
                System.out.println("Server: " + messageFromServer);
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
