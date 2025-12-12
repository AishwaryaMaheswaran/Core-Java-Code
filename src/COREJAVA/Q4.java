package COREJAVA;
public class Q4 {
    public static void main(String[] args) {

        int arr[] = {12, 56, 3, 90, 23};
        int min = arr[0];

        for(int i = 1; i < arr.length; i++)
            if(arr[i] < min)
                min = arr[i];

        System.out.println("Smallest = " + min);
    }
}
