
package com.example.module2.types;

/** Demonstrates common Java data types and operations. */
public final class DataTypeDemo {
    private DataTypeDemo() {}

    public static void run() {
        int whole = 42;            // Integer
        double pi = 3.14159;       // Double (floating point)
        char letter = 'A';         // Character
        boolean flag = true;       // Boolean
        String message = "Hello";  // String

        System.out.println("int whole = " + whole);
        System.out.println("double pi = " + pi);
        System.out.println("char letter = " + letter);
        System.out.println("boolean flag = " + flag);
        System.out.println("String message = " + message);

        // Basic operations
        int sum = whole + 8;
        double area = pi * 2 * 2; // pretend radius=2
        String greet = message + ", world!";

        System.out.println("sum = " + sum);
        System.out.println("area (circle r=2) ≈ " + area);
        System.out.println(greet);
    }
}
