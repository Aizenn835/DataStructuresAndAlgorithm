
package com.example.module2;

import com.example.module2.algorithm.AverageCalculator;
import com.example.module2.algorithm.SortDemo;
import com.example.module2.correctness.CorrectnessDemo;
import com.example.module2.ds.ArrayStack;
import com.example.module2.ds.LinkedQueue;
import com.example.module2.ds.Nodes;
import com.example.module2.types.DataTypeDemo;

import java.util.*;

import static com.example.module2.ds.Nodes.*;


public class App {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println(" === Module 2 Demo Menu ===");
            System.out.println("1) Data types demo");
            System.out.println("2) Compute average of grades (with validation)");
            System.out.println("3) Stack ADT demo");
            System.out.println("4) Queue ADT demo");
            System.out.println("5) Sorting efficiency demo");
            System.out.println("6) Correctness demo (runtime & logical)");
            System.out.println("7) Linked List demo");
            System.out.println("8) Tree demo");
            System.out.println("0) Exit");
            System.out.print("Choice: ");

            String choice = SC.nextLine().trim();
            switch (choice) {
                case "1" -> DataTypeDemo.run();
                case "2" -> runAverage();
                case "3" -> runStackDemo();
                case "4" -> runQueueDemo();
                case "5" -> SortDemo.run();
                case "6" -> CorrectnessDemo.run();
                case "7" -> runLinkedListDemo();
                case "8" -> runTreeFunction();
                case "0" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private static void runAverage() {
        System.out.println("Enter grades (0-100) separated by spaces: ");
        String line = SC.nextLine();
        String[] parts = line.trim().split("\\s+");
        List<Double> grades = new ArrayList<>();
        try {
            for (String p : parts) {
                if (!p.isBlank()) grades.add(Double.parseDouble(p));
            }
            double avg = AverageCalculator.averageValidated(grades);
            System.out.printf(Locale.US, "Average = %.2f ", avg);
        } catch (NumberFormatException e) {
            System.out.println("Please enter numbers only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }
    private static void runStackDemo() {
        ArrayStack<String> stack = new ArrayStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack after pushes: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
    }

    private static void runQueueDemo() {
        LinkedQueue<Integer> q = new LinkedQueue<>();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Queue after enqueues: " + q);
        System.out.println("Front: " + q.front());
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("After dequeue: " + q);
    }
    private static void runLinkedListDemo(){
        LinkedList<Integer> list = new LinkedList<>();

        list.add(15);
        list.add(30);
        list.add(45);

        System.out.println("List: " + list);
        System.out.println("Front: " + list.getFirst());
        System.out.println("Last: " + list.getLast());
        System.out.println("Remove: " + list.remove(2));
        System.out.println("List after removing last: " + list);

    }
    public static void runTreeFunction(){
        Nodes node1 = new Nodes(1);
        Nodes node2 = new Nodes(2);
        Nodes node3 = new Nodes(3);
        Nodes node4 = new Nodes(4);
        Nodes node5 = new Nodes(5);

        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;


        int total = sumValues(node1);
        int leftRoot = valueOfLeft(node2);

        System.out.println("Sum of all values: " + total);
        System.out.println("Sum of left root: " + leftRoot);
        System.out.println("Sum of right root: " + node3.data);

    }
}
