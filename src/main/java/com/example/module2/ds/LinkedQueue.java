
package com.example.module2.ds;

import java.util.NoSuchElementException;

/** Linked-list-based Queue implementation (ADT). */
public class LinkedQueue<T> implements Queue<T> {
    private static class Node<U> {
        U val; Node<U> next;
        Node(U v) { this.val = v; }
    }

    private Node<T> head; // front
    private Node<T> tail; // back
    private int size;

    @Override public void enqueue(T item) {
        Node<T> n = new Node<>(item);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    @Override public T dequeue() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        T v = head.val;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return v;
    }

    @Override public T front() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        return head.val;
    }

    @Override public boolean isEmpty() { return size == 0; }
    @Override public int size() { return size; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = head;
        boolean first = true;
        while (cur != null) {
            if (!first) sb.append(',').append(' ');
            sb.append(cur.val);
            first = false;
            cur = cur.next;
        }
        return sb.append(']').toString();
    }
}
