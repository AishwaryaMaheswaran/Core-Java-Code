package COREJAVA;
public class ATMMinimumNotes {
    public static void main(String[] args) {

        int amount = 3700;
        int notes[] = {2000, 500, 200, 100};

        System.out.println("Amount: " + amount);
        System.out.println("Notes Dispensed:");

        for (int note : notes) {
            if (amount >= note) {
                int count = amount / note;   
                amount = amount % note;    
                System.out.println(note + " x " + count);
            }
        }
    }
}

