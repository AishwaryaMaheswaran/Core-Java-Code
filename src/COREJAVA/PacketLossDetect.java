package COREJAVA;
public class PacketLossDetect {
    public static void main(String[] args) {

        int packets[] = {100, 101, 103, 104, 107};

        System.out.println("Missing Packet IDs:");

        for (int i = 0; i < packets.length - 1; i++) {
            int current = packets[i];
            int next = packets[i + 1];

            for (int id = current + 1; id < next; id++) {
                System.out.println(id);
            }
        }
    }
}
