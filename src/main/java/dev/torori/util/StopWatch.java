package dev.torori.util;

public class StopWatch() {
    private long current;

    public StopWatch() {
        this.current = System.currentTimeMillis();
    }

    public boolean passed(final long delay) {
            return System.currentTimeMillis() - this.current >= delay;
    }
}