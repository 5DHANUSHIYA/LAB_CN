import java.io.*;
import java.net.*;

public class SimpleWebServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(8080);
        System.out.println("Server running at http://localhost:8080/");

        while (true) {
            Socket socket = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream());

            while (in.readLine().length() != 0); // Skip headers

            out.println("HTTP/1.0 200 OK");
            out.println("Content-Type: text/html\n");
            out.println("<h1>Hello from Simple Web Server</h1>");
            out.flush();
            socket.close();
        }
    }
}
