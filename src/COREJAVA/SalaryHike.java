package COREJAVA;
public class SalaryHike {
    public static void main(String[] args) {

        int performance[] = {9, 7, 4, 10, 6};
        double salary[]   = {50000, 45000, 40000, 60000, 42000};

        for (int i = 0; i < performance.length; i++) {
            double hike = 0;
            if (performance[i] >= 9)
                hike = salary[i] * 0.40;
            else if (performance[i] >= 7)
                hike = salary[i] * 0.25;
            else if (performance[i] >= 5)
                hike = salary[i] * 0.10;

            double newSalary = salary[i] + hike;

            System.out.println("Employee " + i + ": Old = " + salary[i] +
                               ", New = " + newSalary);
        }
    }
}

