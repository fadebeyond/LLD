package org.gaurang.lld.snake_ladder.Entity;

public class Dice {

    public int getValue() {
        return (int) (Math.random() * faces) + 1;
    }

    public int getFaces() {
        return faces;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public Dice(int faces) {
        this.faces = faces;
    }

    private int faces;
    private int value;

}
