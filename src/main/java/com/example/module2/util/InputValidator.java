
package com.example.module2.util;

import java.util.List;

/** Input validation helpers. */
public final class InputValidator {
    private InputValidator() {}

    /** Ensures list is not null/empty and values are within [0, 100]. */
    public static void validateGrades(List<Double> grades) {
        if (grades == null || grades.isEmpty()) {
            throw new IllegalArgumentException("grade list cannot be empty");
        }
        for (double g : grades) {
            if (Double.isNaN(g) || g < 0 || g > 100) {
                throw new IllegalArgumentException("each grade must be between 0 and 100");
            }
        }
    }
}
