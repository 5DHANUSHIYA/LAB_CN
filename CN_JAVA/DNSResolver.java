import java.net.*;
import java.util.Scanner;

public class DNSResolver {
    public static void main(String[] args) throws UnknownHostException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter domain: ");
        String domain = sc.nextLine();

        InetAddress address = InetAddress.getByName(domain);
        System.out.println("IP Address: " + address.getHostAddress());
    }
}
