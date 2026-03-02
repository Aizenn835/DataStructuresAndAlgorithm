
package com.example.module2.ds;

public interface Queue<T> {
    void enqueue(T item);
    T dequeue();
    T front();
    boolean isEmpty();
    int size();
}
