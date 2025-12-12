package COREJAVA;
public class Q9 {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 2, 2, 5};
        int element = 2;
        int count = 0;

        for(int x : arr)
            if(x == element)
                count++;

        System.out.println("Frequency = " + count);
    }
}

