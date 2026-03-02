
package com.example.module2;

import com.example.module2.ds.ArrayStack;
import com.example.module2.ds.LinkedQueue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class StackQueueTest {
    @Test
    void stack_push_pop() {
        ArrayStack<Integer> s = new ArrayStack<>();
        s.push(1); s.push(2); s.push(3);
        Assertions.assertEquals(3, s.size());
        Assertions.assertEquals(3, s.pop());
        Assertions.assertEquals(2, s.peek());
    }

    @Test
    void queue_enqueue_dequeue() {
        LinkedQueue<String> q = new LinkedQueue<>();
        q.enqueue("A"); q.enqueue("B");
        Assertions.assertEquals(2, q.size());
        Assertions.assertEquals("A", q.front());
        Assertions.assertEquals("A", q.dequeue());
        Assertions.assertEquals(1, q.size());
    }
}
