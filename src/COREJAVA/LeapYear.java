package COREJAVA;
import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int year = Sc.nextInt();

        if(year % 400 == 0)
            System.out.println("Leap Year");
        if(year % 100 == 0 && year % 400 != 0)
            System.out.println("Not a Leap Year");
        if(year % 4 == 0 && year % 100 != 0)
            System.out.println("Leap Year");
        if(year % 4 != 0)
            System.out.println("Not a Leap Year");
    }
}
