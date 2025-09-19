public class StopAndWait {
    public static void main(String[] args) {
        int[] frames = {1, 2, 3, 4, 5};

        for (int frame : frames) {
            System.out.println("Sending frame: " + frame);
            System.out.println("Waiting for ACK...");

            // Simulate ACK (no timeout/retransmission logic here)
            System.out.println("ACK received for frame: " + frame + "\n");
        }
    }
}
