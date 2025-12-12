package COREJAVA;
public class FaultySensorFix {
    public static void main(String[] args) {
        
        int readings[] = {30, 31, 32, 80, 33, 34, 100, 35, 36};
        
        System.out.println("Original Readings:");
        printArray(readings);

        for (int i = 1; i < readings.length - 1; i++) {
            if (readings[i] > readings[i - 1] + 20) {
                readings[i] = (readings[i - 1] + readings[i + 1]) / 2;
            }
        }

        System.out.println("\nCorrected Readings:");
        printArray(readings);
    }

    static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

