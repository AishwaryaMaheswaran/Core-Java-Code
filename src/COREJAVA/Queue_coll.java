package COREJAVA;

import java.util.Queue;
import java.util.LinkedList;
public class Queue_coll {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        System.out.println("Queue: " + queue);
        System.out.println("Removed: " + queue.poll());
        System.out.println("Queue after poll: " + queue);
    }
}