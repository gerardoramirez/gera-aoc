package aoc.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.Test;

class CharMapTest {
    @Test
    void parseDropsATrailingNewline() {
        CharMap map = CharMap.parse("AB\nCD\n");
        assertEquals(2, map.rows());
        assertEquals(2, map.cols());
        assertEquals('D', map.get(new Pos(1, 1)));
        assertEquals("AB\nCD", map.toString());
    }

    @Test
    void parseKeepsABlankLineInTheMiddle() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> CharMap.parse("AB\n\nCD"));
        assertTrue(error.getMessage().contains("Row 1"));
    }

    @Test
    void parseRejectsJaggedRows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> CharMap.parse("AB\nC"));
        assertTrue(error.getMessage().contains("Row 1"));
        assertTrue(error.getMessage().contains("expected 2"));
    }

    @Test
    void findWalksRowByRow() {
        CharMap map = CharMap.parse("..S\nS.S");
        assertEquals(List.of(new Pos(0, 2), new Pos(1, 0), new Pos(1, 2)), map.find('S'));
        assertEquals(List.of(), map.find('X'));
    }

    @Test
    void neighborsStayInsideTheMap() {
        CharMap map = CharMap.parse("ABC\nDEF\nGHI");
        Pos corner = new Pos(0, 0);
        assertEquals(List.of(new Pos(0, 1), new Pos(1, 0)), map.neighbors4(corner));
        assertEquals(List.of(new Pos(0, 1), new Pos(1, 1), new Pos(1, 0)), map.neighbors8(corner));
        assertEquals(
                List.of(new Pos(0, 1), new Pos(1, 2), new Pos(2, 1), new Pos(1, 0)),
                map.neighbors4(new Pos(1, 1)));
        assertFalse(map.contains(new Pos(-1, 0)));
        assertFalse(map.contains(new Pos(0, 3)));
        assertThrows(IndexOutOfBoundsException.class, () -> map.get(new Pos(3, 0)));
    }

    @Test
    void setAndCopyDoNotShareCells() {
        CharMap map = CharMap.parse("AB\nCD");
        CharMap copy = map.copy();

        copy.set(new Pos(0, 0), 'Z');
        assertEquals('A', map.get(new Pos(0, 0)));
        assertEquals('Z', copy.get(new Pos(0, 0)));

        map.set(new Pos(1, 1), 'Q');
        assertEquals('D', copy.get(new Pos(1, 1)));
        assertEquals("AB\nCQ", map.toString());
    }

    @Test
    void printFindStopsAtTheLimit() {
        CharMap map = CharMap.parse("..S\nS.S");
        assertEquals("0,2" + System.lineSeparator() + "1,0" + System.lineSeparator(), capture(() -> map.printFind('S', 2)));
        assertEquals("", capture(() -> map.printFind('S', 0)));
        assertEquals(
                "0,2" + System.lineSeparator() + "1,0" + System.lineSeparator() + "1,2" + System.lineSeparator(),
                capture(() -> map.printFind('S', 10)));
    }

    private static String capture(Runnable action) {
        PrintStream saved = System.out;
        var buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
            return buffer.toString();
        } finally {
            System.setOut(saved);
        }
    }
}
