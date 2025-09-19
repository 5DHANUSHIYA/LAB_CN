public class RoutingTable {
    public static void main(String[] args) {
        String[][] table = {
            {"192.168.1.0", "255.255.255.0", "192.168.1.1", "1"},
            {"10.0.0.0",    "255.0.0.0",     "10.0.0.1",    "2"},
            {"172.16.0.0",  "255.240.0.0",   "172.16.0.1",  "3"},
            {"0.0.0.0",     "0.0.0.0",       "192.168.1.1", "5"}
        };

        System.out.printf("%-15s %-15s %-15s %-8s%n", "Network", "Netmask", "Gateway", "Distance");
        for (String[] row : table) {
            System.out.printf("%-15s %-15s %-15s %-8s%n", row[0], row[1], row[2], row[3]);
        }
    }
}
