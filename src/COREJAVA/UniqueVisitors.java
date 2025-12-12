package COREJAVA;

import java.util.LinkedHashSet;

public class UniqueVisitors {
    public static void main(String[] args) {

        int visitors[] = {101, 102, 101, 103, 104, 102, 105};

        LinkedHashSet<Integer> unique = new LinkedHashSet<>();

        for (int v : visitors) {
            unique.add(v);
        }

        System.out.println("Unique Visitors:");
        for (int id : unique) {
            System.out.print(id + " ");
        }
    }
}
