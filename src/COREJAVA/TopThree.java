package COREJAVA;


public class TopThree {
    public static void main(String[] args) {

        int marks[] = {78, 92, 85, 60, 99, 88, 73};
        int first = Integer.MIN_VALUE;  
        int second = Integer.MIN_VALUE; 
        int third = Integer.MIN_VALUE;   

        for (int m : marks) {

            
            if (m > first) {
                third = second;   // shift
                second = first;
                first = m;
            }
           
            else if (m > second && m != first) {
                third = second;
                second = m;
            }
            
            else if (m > third && m != second && m != first) {
                third = m;
            }
        }

        System.out.println("Top 3 Students Marks:");
        System.out.println("1st Highest : " + first);
        System.out.println("2nd Highest : " + second);
        System.out.println("3rd Highest : " + third);
    }
}
