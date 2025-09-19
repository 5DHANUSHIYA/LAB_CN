import java.io.*;
import java.net.*;

public class FileTransferClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 4000);
        InputStream is = socket.getInputStream();
        FileOutputStream fos = new FileOutputStream("received.txt");

        byte[] buffer = new byte[1024];
        int read;
        while ((read = is.read(buffer)) > 0) {
            fos.write(buffer, 0, read);
        }

        fos.close();
        socket.close();
    }
}
