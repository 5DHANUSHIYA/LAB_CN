import java.net.*;

public class PingSimulation {
    public static void main(String[] args) throws Exception {
        InetAddress ip = InetAddress.getByName("google.com");
        System.out.println("Pinging " + ip);

        if (ip.isReachable(3000)) {
            System.out.println("Host is reachable");
        } else {
            System.out.println("Host is not reachable");
        }
    }
}
