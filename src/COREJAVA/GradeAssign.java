package COREJAVA;
public class GradeAssign {
    public static void main(String[] args) {
        int percentage = 82;

        if(percentage > 90)
            System.out.println("Grade A");
        if(percentage > 75 && percentage <= 90)
            System.out.println("Grade B");
        if(percentage > 65 && percentage <= 75)
            System.out.println("Grade C");
    }
}
