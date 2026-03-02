
package com.example.module2.algorithm;

import com.example.module2.util.InputValidator;
import java.util.List;

/**
 * Computes averages with validation to demonstrate correctness.
 */
public final class AverageCalculator {
    private AverageCalculator() {}

    public static double averageValidated(List<Double> values) {
        InputValidator.validateGrades(values);
        double sum = 0.0;
        for (double v : values) sum += v;
        return sum / values.size();
    }

    /** A deliberately WRONG implementation to illustrate a logical error. */
    public static double buggyAverageAssumingTen(List<Double> values) {
        double sum = 0.0;
        for (double v : values) sum += v;
        return sum / 10.0; // logical error if size != 10
    }
}
