package COREJAVA;
public class Task25 {
    public static void main(String[] args) {

        String price = "299.99";
        double p = Double.parseDouble(price);

        double total = p + (p * 0.18);

        System.out.println(total);
    }
}
