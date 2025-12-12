package COREJAVA;
public class Q10 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40};

        int temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;

        for(int x : arr)
            System.out.println(x);
    }
}
