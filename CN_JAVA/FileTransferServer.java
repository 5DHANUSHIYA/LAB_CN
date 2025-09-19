import java.io.*;
import java.net.*;

public class FileTransferServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(4000);
            System.out.println("Server started. Waiting for client...");

            Socket socket = server.accept();
            System.out.println("Client connected!");

            File file = new File("file.txt"); // same folder as .java files
            if (!file.exists()) {
                System.out.println("Error: file.txt not found!");
                socket.close();
                server.close();
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            OutputStream os = socket.getOutputStream();

            byte[] buffer = new byte[1024];
            int read;
            while ((read = fis.read(buffer)) != -1) {
                os.write(buffer, 0, read);
            }

            os.flush();
            fis.close();
            socket.close();
            server.close();
            System.out.println("File sent successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
