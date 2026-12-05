package aoc.util;

import java.util.List;

/**
 * A step on a map, clockwise from north in 45-degree increments. Row increases downward, so north
 * is row {@code -1}. {@link #turnRight} and {@link #turnLeft} are quarter turns, two steps around
 * this cycle.
 */
public enum Dir {
    N(-1, 0),
    NE(-1, 1),
    E(0, 1),
    SE(1, 1),
    S(1, 0),
    SW(1, -1),
    W(0, -1),
    NW(-1, -1);

    public static final List<Dir> CARDINAL = List.of(N, E, S, W);
    public static final List<Dir> ALL = List.of(values());

    private final int rowDelta;
    private final int colDelta;

    Dir(int rowDelta, int colDelta) {
        this.rowDelta = rowDelta;
        this.colDelta = colDelta;
    }

    public int rowDelta() {
        return rowDelta;
    }

    public int colDelta() {
        return colDelta;
    }

    public Dir turnRight() {
        return ALL.get((ordinal() + 2) % ALL.size());
    }

    public Dir turnLeft() {
        return ALL.get((ordinal() + ALL.size() - 2) % ALL.size());
    }

    public Dir reverse() {
        return ALL.get((ordinal() + 4) % ALL.size());
    }
}
