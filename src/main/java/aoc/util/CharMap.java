package aoc.util;

import java.util.ArrayList;
import java.util.List;

/**
 * A mutable character grid. {@link #parse} follows {@code aoc.Day.grid}: trailing whitespace on the
 * whole input is dropped, blank lines in the middle are kept, and a trailing newline does not add
 * a row. Every row must be the same length.
 */
public final class CharMap {
    private final char[][] cells;

    private CharMap(char[][] cells) {
        this.cells = cells;
    }

    public static CharMap parse(String input) {
        if (input.isBlank()) {
            return new CharMap(new char[0][]);
        }
        List<String> rows = input.stripTrailing().lines().toList();
        if (rows.isEmpty()) {
            return new CharMap(new char[0][]);
        }
        int width = rows.get(0).length();
        char[][] cells = new char[rows.size()][];
        for (int row = 0; row < rows.size(); row++) {
            String line = rows.get(row);
            if (line.length() != width) {
                throw new IllegalArgumentException(
                        "Row " + row + " has length " + line.length() + ", expected " + width);
            }
            cells[row] = line.toCharArray();
        }
        return new CharMap(cells);
    }

    public int rows() {
        return cells.length;
    }

    public int cols() {
        return cells.length == 0 ? 0 : cells[0].length;
    }

    public boolean contains(Pos pos) {
        return pos.row() >= 0 && pos.row() < rows() && pos.col() >= 0 && pos.col() < cols();
    }

    public char get(Pos pos) {
        check(pos);
        return cells[pos.row()][pos.col()];
    }

    public void set(Pos pos, char value) {
        check(pos);
        cells[pos.row()][pos.col()] = value;
    }

    /** Every match, row by row from left to right. */
    public List<Pos> find(char target) {
        var found = new ArrayList<Pos>();
        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                if (cells[row][col] == target) {
                    found.add(new Pos(row, col));
                }
            }
        }
        return found;
    }

    /**
     * Prints up to {@code limit} locations of {@code target}, in {@link #find} order, one {@code
     * row,col} per line. Zero or less prints nothing. A limit past the last match prints every
     * one.
     */
    public void printFind(char target, int limit) {
        int printed = 0;
        for (Pos pos : find(target)) {
            if (printed >= limit) {
                break;
            }
            System.out.println(pos.row() + "," + pos.col());
            printed++;
        }
    }

    /** In-bounds orthogonal neighbors, in {@link Dir#CARDINAL} order. */
    public List<Pos> neighbors4(Pos pos) {
        return neighbors(pos, Dir.CARDINAL);
    }

    /** In-bounds neighbors in all eight directions, clockwise from north. */
    public List<Pos> neighbors8(Pos pos) {
        return neighbors(pos, Dir.ALL);
    }

    public CharMap copy() {
        char[][] clone = new char[rows()][];
        for (int row = 0; row < rows(); row++) {
            clone[row] = cells[row].clone();
        }
        return new CharMap(clone);
    }

    @Override
    public String toString() {
        var builder = new StringBuilder();
        for (int row = 0; row < rows(); row++) {
            if (row > 0) {
                builder.append('\n');
            }
            builder.append(cells[row]);
        }
        return builder.toString();
    }

    private List<Pos> neighbors(Pos pos, List<Dir> dirs) {
        var next = new ArrayList<Pos>();
        for (Dir dir : dirs) {
            Pos neighbor = pos.plus(dir);
            if (contains(neighbor)) {
                next.add(neighbor);
            }
        }
        return next;
    }

    private void check(Pos pos) {
        if (!contains(pos)) {
            throw new IndexOutOfBoundsException(pos + " is outside " + rows() + "x" + cols());
        }
    }
}
