package org.gaurang.lld.snake_ladder.Entity;

public class Ladder {

    private final int start;
    private final int end;

    public Ladder(int start, int end) {
        // CRITICAL: Ladders ALWAYS go UP! end must be greater than start
        if (end <= start) {
            throw new IllegalArgumentException("Ladder end (" + end + ") must be greater than start (" + start + ")! Ladders go UP!");
        }
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }
}
