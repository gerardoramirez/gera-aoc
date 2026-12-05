package aoc.util;

/**
 * A cell on a map. Row 0 is the first line and column 0 is the first character. Row increases
 * downward, matching {@code aoc.Day.grid}.
 */
public record Pos(int row, int col) {
    public Pos plus(Dir dir) {
        return new Pos(row + dir.rowDelta(), col + dir.colDelta());
    }

    public int manhattan(Pos other) {
        return Math.abs(row - other.row) + Math.abs(col - other.col);
    }
}
