package COREJAVA;
public class LongestStreak {
    public static void main(String[] args) {

        int steps[] = {6000, 7000, 3000, 8000, 9000, 10000, 2000};

        int maxStreak = 0;
        int currentStreak = 0;

        for (int s : steps) {
            if (s > 5000) {
                currentStreak++;
                if (currentStreak > maxStreak)
                    maxStreak = currentStreak;
            } else {
                currentStreak = 0; // reset
            }
        }

        System.out.println("Longest Workout Streak = " + maxStreak + " days");
    }
}

