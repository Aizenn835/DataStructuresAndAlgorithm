
package com.example.module2.ds;

import java.util.Arrays;
import java.util.EmptyStackException;

/** Array-based Stack implementation (ADT). */
public class ArrayStack<T> implements Stack<T> {
    private Object[] data = new Object[8];
    private int top = 0;

    @Override public void push(T item) {
        ensureCapacity(top + 1);
        data[top++] = item;
    }

    @Override public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        @SuppressWarnings("unchecked") T val = (T) data[--top];
        data[top] = null; // help GC
        return val;
    }

    @Override public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        @SuppressWarnings("unchecked") T val = (T) data[top - 1];
        return val;
    }

    @Override public boolean isEmpty() { return top == 0; }
    @Override public int size() { return top; }

    private void ensureCapacity(int min) {
        if (min > data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
    }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < top; i++) {
            if (i > 0) sb.append(',').append(' ');
            sb.append(data[i]);
        }
        return sb.append(']').toString();
    }
}
