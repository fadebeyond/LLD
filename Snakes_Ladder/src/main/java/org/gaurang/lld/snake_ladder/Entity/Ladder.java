package org.gaurang.lld.snake_ladder.Entity;

public class Ladder {

    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    private final int start;
    private final int end;

}
