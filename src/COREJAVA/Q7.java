package COREJAVA;
public class Q7 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40};
        int search = 30;
        boolean found = false;

        for(int x : arr) {
            if(x == search) {
                found = true;
                break;
            }
        }

        if(found) System.out.println("Found");
        else System.out.println("Not Found");
    }
}
