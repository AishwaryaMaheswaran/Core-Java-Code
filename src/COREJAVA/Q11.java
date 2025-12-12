package COREJAVA;
import java.util.Arrays;

public class Q11 {
    public static void main(String[] args) {

        int arr[] = {30, 10, 50, 20};

        Arrays.sort(arr);

        for(int x : arr)
            System.out.println(x);
    }
}
