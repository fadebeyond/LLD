package org.gaurang.lld.snake_ladder.Entity;

public class Snake {

    private final int head;
    private final int tail;

    public Snake(int head, int tail) {
        // CRITICAL: Snakes ALWAYS go DOWN! head must be greater than tail
        if (head <= tail) {
            throw new IllegalArgumentException("Snake head (" + head + ") must be greater than tail (" + tail + ")! Snakes go DOWN!");
        }
        this.head = head;
        this.tail = tail;
    }

    public int getHead() {
        return head;
    }

    public int getTail() {
        return tail;
    }
}
