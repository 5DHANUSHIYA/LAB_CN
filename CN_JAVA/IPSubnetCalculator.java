import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class IPSubnetCalculator {

    // ✅ Validate IPv4 Address
    public static boolean isValidIP(String ip) {
        String regex = 
            "^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)" +
            "(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$";
        return ip.matches(regex);
    }

    // ✅ Calculate subnet details
    public static void calculateSubnet(String ip, String subnetMask) throws UnknownHostException {
        InetAddress inetAddress = InetAddress.getByName(ip);
        InetAddress mask = InetAddress.getByName(subnetMask);

        byte[] ipBytes = inetAddress.getAddress();
        byte[] maskBytes = mask.getAddress();
        byte[] network = new byte[4];
        byte[] broadcast = new byte[4];

        for (int i = 0; i < 4; i++) {
            network[i] = (byte) (ipBytes[i] & maskBytes[i]);
            broadcast[i] = (byte) (network[i] | ~maskBytes[i]);
        }

        InetAddress networkAddress = InetAddress.getByAddress(network);
        InetAddress broadcastAddress = InetAddress.getByAddress(broadcast);

        System.out.println("\n===== Subnet Information =====");
        System.out.println("IP Address      : " + inetAddress.getHostAddress());
        System.out.println("Subnet Mask     : " + subnetMask);
        System.out.println("Network Address : " + networkAddress.getHostAddress());
        System.out.println("Broadcast Addr  : " + broadcastAddress.getHostAddress());

        // Number of hosts
        int prefix = subnetMaskToPrefix(subnetMask);
        long hosts = (long) Math.pow(2, 32 - prefix) - 2;
        System.out.println("Total Hosts     : " + hosts);

        System.out.println("===============================");
    }

    // Convert subnet mask to prefix (e.g., 255.255.255.0 -> /24)
    private static int subnetMaskToPrefix(String subnetMask) {
        String[] parts = subnetMask.split("\\.");
        int count = 0;
        for (String part : parts) {
            int val = Integer.parseInt(part);
            count += Integer.bitCount(val);
        }
        return count;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter IP Address: ");
        String ip = sc.nextLine();

        if (!isValidIP(ip)) {
            System.out.println("❌ Invalid IP Address!");
            return;
        }

        System.out.print("Enter Subnet Mask (e.g. 255.255.255.0): ");
        String mask = sc.nextLine();

        if (!isValidIP(mask)) {
            System.out.println("❌ Invalid Subnet Mask!");
            return;
        }

        calculateSubnet(ip, mask);
    }
}
