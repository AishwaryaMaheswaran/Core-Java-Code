package COREJAVA;
public class Task24 {
    public static void main(String[] args) {
        long num = 32000;

        if (num >= Byte.MIN_VALUE && num <= Byte.MAX_VALUE)
            System.out.println("byte");
        else if (num >= Short.MIN_VALUE && num <= Short.MAX_VALUE)
            System.out.println("short");
        else if (num >= Integer.MIN_VALUE && num <= Integer.MAX_VALUE)
            System.out.println("int");
        else
            System.out.println("long");
    }
}

