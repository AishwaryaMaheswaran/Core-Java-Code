package COREJAVA;


import java.util.*;

public class Collection_methods {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();

        // add()
        items.add("Pen");
        items.add("Book");
        items.add("Notebook");

        // get(index)
        System.out.println("Item at index 1: " + items.get(1));

        // size()
        System.out.println("Total items: " + items.size());

        
        System.out.println("Contains 'Pen'? " + items.contains("Pen"));
        items.remove("Book");

        
        System.out.println("Is list empty? " + items.isEmpty());

        
        System.out.println("Items:");
        for (String item : items) {
            System.out.println(item);
        }
    }
}
