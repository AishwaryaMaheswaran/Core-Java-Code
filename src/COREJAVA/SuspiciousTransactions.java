package COREJAVA;
public class SuspiciousTransactions {
    public static void main(String[] args) {

        int withdrawals[] = {15000, 52000, 49000, 70000, 30000};

        System.out.println("Suspicious Transactions at indices:");

        for (int i = 0; i < withdrawals.length; i++) {
            if (withdrawals[i] > 50000) {
                System.out.println("Index " + i + " → Amount: " + withdrawals[i]);
            }
        }
    }
}
