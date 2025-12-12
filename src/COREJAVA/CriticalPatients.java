package COREJAVA;
public class CriticalPatients {
    public static void main(String[] args) {

        int oxygen[] = {95, 88, 92, 76, 89, 91};

        System.out.println("Critical Patients (oxygen < 90) at indices:");

        for (int i = 0; i < oxygen.length; i++) {
            if (oxygen[i] < 90) {
                System.out.println("Patient at index " + i + " → " + oxygen[i]);
            }
        }
    }
}

