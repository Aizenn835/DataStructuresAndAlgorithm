
package com.example.module2.correctness;

import com.example.module2.algorithm.AverageCalculator;
import java.util.List;

/**
 * Illustrates different error categories:
 * - Syntax errors: cannot compile, so shown in comments only.
 * - Runtime errors: e.g., division by zero inside try/catch.
 * - Logical errors: code runs but yields wrong results.
 */
public final class CorrectnessDemo {
    private CorrectnessDemo() {}

    public static void run() {
        System.out.println("-- Runtime error example (handled) --");
        try {
            int x = 10 / 0; // will throw ArithmeticException
            System.out.println(x); // never reached
        } catch (ArithmeticException ex) {
            System.out.println("Caught division by zero: " + ex.getMessage());
        }

        System.out.println("-- Logical error example --");
        List<Double> values = List.of(90.0, 80.0, 70.0, 85.0, 95.0, 88.0, 92.0, 76.0); // 8 values
        double correct = AverageCalculator.averageValidated(values);
        double wrong = AverageCalculator.buggyAverageAssumingTen(values);
        System.out.printf("Correct average: %.2f, Wrong (assumed 10): %.2f ", correct, wrong);

        // Syntax error example (commented):
        // int a = "not a number"; // type mismatch -> compiler error
    }
}
