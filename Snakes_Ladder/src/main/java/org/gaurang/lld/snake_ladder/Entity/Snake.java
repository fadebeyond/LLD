package org.gaurang.lld.snake_ladder.Entity;

public class Snake {


    public Snake(int head, int tail) {
        this.head = head;
        this.tail = tail;
    }

    public int getHead() {
        return head;
    }

    public int getTail() {
        return tail;
    }

    private final int head;
    private final int tail;
}
