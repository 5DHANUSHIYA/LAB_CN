import java.net.*;
import java.util.*;

public class MACAddress {
    public static void main(String[] args) throws Exception {
        InetAddress address = InetAddress.getLocalHost();
        NetworkInterface ni = NetworkInterface.getByInetAddress(address);
        byte[] mac = ni.getHardwareAddress();

        System.out.print("MAC Address: ");
        for (byte b : mac) {
            System.out.format("%02X:", b);
        }
    }
}
