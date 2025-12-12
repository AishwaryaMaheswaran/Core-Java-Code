package COREJAVA;
public class Discount {
    public static void main(String[] args) {

        int bill = 5000;

        if(bill >= 5000)
            System.out.println("Discount = 500");
        if(bill >= 4000 && bill < 5000)
            System.out.println("Discount = 400");
        if(bill >= 3000 && bill < 4000)
            System.out.println("Discount = 300");
        if(bill >= 2000 && bill < 3000)
            System.out.println("Discount = 200");
        if(bill >= 1000 && bill < 2000)
            System.out.println("Discount = 100");
    }
}

