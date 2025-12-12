package COREJAVA;

public class Q18 {
    public static void main(String[] args) {

        int arr[] = {1, 2, 4, 5};
        int n = arr.length + 1;

        int sumN = n * (n + 1) / 2;
        int sumArr = 0;

        for(int x : arr)
            sumArr += x;

        int missing = sumN - sumArr;
        System.out.println("Missing = " + missing);
    }
}
