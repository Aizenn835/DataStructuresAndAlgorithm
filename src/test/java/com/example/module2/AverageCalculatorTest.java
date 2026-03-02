
package com.example.module2;

import com.example.module2.algorithm.AverageCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

public class AverageCalculatorTest {
    @Test
    void average_of_valid_values() {
        double avg = AverageCalculator.averageValidated(List.of(100.0, 90.0, 80.0));
        Assertions.assertEquals(90.0, avg, 1e-9);
    }

    @Test
    void average_throws_on_empty_list() {
        Assertions.assertThrows(IllegalArgumentException.class,
            () -> AverageCalculator.averageValidated(List.of()));
    }
}
