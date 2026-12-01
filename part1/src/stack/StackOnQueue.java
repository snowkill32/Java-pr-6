package stack;

import java.util.ArrayDeque;
import java.util.EmptyStackException;
import java.util.Queue;

public class StackOnQueue {
    private final Queue<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        int previousSize = queue.size();
        queue.offer(x);
        for (int i = 0; i < previousSize; i++) {
            queue.offer(queue.poll());
        }
    }

    public int pop() {
        Integer value = queue.poll();
        if (value == null) {
            throw new EmptyStackException();
        }
        return value;
    }

    public int top() {
        Integer value = queue.peek();
        if (value == null) {
            throw new EmptyStackException();
        }
        return value;
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            Integer value = queue.poll();
            queue.offer(value);
            if (i > 0) {
                result.append(", ");
            }
            result.append(value);
        }
        return result.append("]").toString();
    }
}
