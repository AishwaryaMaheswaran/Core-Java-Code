package COREJAVA;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// A Collection is a framework (set of classes & interfaces)
// used to store, retrieve, manipulate, and communicate data efficiently.

public class Intro_collection {

    public static void main(String[] args) {

        // List example — order matters, duplicates allowed
        List<String> shoppingList = new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Bread");
        shoppingList.add("Milk"); // duplicate
        System.out.println("List: " + shoppingList);

        // Set example — duplicates NOT allowed
        Set<String> students = new HashSet<>();
        students.add("Divya");
        students.add("John");
        students.add("Divya"); // duplicate ignored
        System.out.println("Set: " + students);

        // Queue example — FIFO order
        Queue<String> line = new LinkedList<>();
        line.add("A");
        line.add("B");
        line.add("C");
        System.out.println("Queue: " + line);
        System.out.println("Removed: " + line.poll());
        System.out.println("After poll: " + line);


        Map<Integer, String> rollNoToName = new HashMap<>();
        rollNoToName.put(1, "Divya");
        rollNoToName.put(2, "John");
        rollNoToName.put(1, "Updated Divya"); 
        System.out.println("Map: " + rollNoToName);
    }
}


