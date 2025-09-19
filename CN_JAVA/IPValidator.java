import java.net.*;
import java.util.regex.*;

public class IPValidator {
    public static void main(String[] args) throws UnknownHostException {
        String ip = "192.168.1.1";
        Pattern pattern = Pattern.compile(
            "^([0-9]{1,3}\\.){3}[0-9]{1,3}$");

        if (pattern.matcher(ip).matches()) {
            System.out.println(ip + " is a valid IP.");
            InetAddress inet = InetAddress.getByName(ip);
            System.out.println("Host Name: " + inet.getHostName());
        } else {
            System.out.println("Invalid IP.");
        }
    }
}
