package ru.voronin.lab5;

import java.util.*;

public class ReverseQueue<T> {
    private final Queue<T> queue;

    public ReverseQueue(Collection<T> items) {
        if (items.isEmpty()) throw new IllegalArgumentException("Очередь не должна быть пустой");
        this.queue = new ArrayDeque<>(items);
    }

    public List<T> reversed() {
        Deque<T> stack = new ArrayDeque<>();
        for (T item : queue) stack.push(item);
        return new ArrayList<>(stack);
    }

    @Override
    public String toString() {
        return "Очередь: " + queue;
    }
}
