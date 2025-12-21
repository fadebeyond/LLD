package org.gaurang.lld.snake_ladder.Entity;

public class Dice {

    private int faces;
    private int value;

    public Dice(int faces) {
        this.faces = faces;
    }

    public int getValue() {
        return (int) (Math.random() * faces) + 1;
    }

    public int getFaces() {
        return faces;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
