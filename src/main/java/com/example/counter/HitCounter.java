package com.example.counter;

public class HitCounter {
    private int count;

    /** Adds one hit. Called from many threads at once. */
    public void hit() {
        count++;
    }

    public int get() {
        return count;
    }

    public void reset() {
        this.count = 0;
    }
}
