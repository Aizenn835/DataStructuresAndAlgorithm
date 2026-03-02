
package com.example.module2.algorithm;

import java.util.Arrays;
import java.util.Random;

/**
 * Shows efficiency differences between bubble sort and Arrays.sort.
 */
public final class SortDemo {
    private SortDemo() {}

    public static void run() {
        int n = 2000; // keep modest for quick demo
        int[] a1 = randomArray(n);
        int[] a2 = Arrays.copyOf(a1, a1.length);

        long t1 = System.nanoTime();
        bubbleSort(a1);
        long t2 = System.nanoTime();
        Arrays.sort(a2);
        long t3 = System.nanoTime();

        System.out.printf("Bubble sort: %.2f ms ", (t2 - t1)/1e6);
        System.out.printf("Arrays.sort: %.2f ms ", (t3 - t2)/1e6);
    }

    private static int[] randomArray(int n) {
        Random r = new Random(42);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = r.nextInt(1_000_000);
        return a;
    }

    // O(n^2) bubble sort for demonstration only
    public static void bubbleSort(int[] a) {
        boolean swapped;
        for (int i = 0; i < a.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j+1]) {
                    int tmp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
