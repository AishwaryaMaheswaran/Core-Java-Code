package COREJAVA;
public class BiggestofFour {
    public static void main(String[] args) {

        int a = 10, b = 25, c = 5, d = 30;

        if(a > b) {
            if(a > c) {
                if(a > d)
                    System.out.println("Biggest = " + a);
            }
        }
        if(b > a) {
            if(b > c) {
                if(b > d)
                    System.out.println("Biggest = " + b);
            }
        }
        if(c > a) {
            if(c > b) {
                if(c > d)
                    System.out.println("Biggest = " + c);
            }
        }
        if(d > a) {
            if(d > b) {
                if(d > c)
                    System.out.println("Biggest = " + d);
            }
        }
    }
}
