package COREJAVA;
import java.util.Scanner;
public class login{
    public static void main(String[] args) {
        Scanner devi = new Scanner(System.in);

        String Username = "devi";
        String Password = "password123";

        while (true) {   
            System.out.print("Enter userName: ");
            String user = devi.nextLine();
            System.out.print("Enter password: ");
            String pass = devi.nextLine();
            if (user.equals(Username) && pass.equals(Password)) {
                System.out.println("Login successful");
                break;   
            } else {
                System.out.println("Login failed, try again");
            }
        }

        devi.close();
    }
}


