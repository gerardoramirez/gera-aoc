package aoc.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class PosDirTest {
    @Test
    void plusStepsInTheDirection() {
        Pos start = new Pos(1, 1);
        assertEquals(new Pos(0, 1), start.plus(Dir.N));
        assertEquals(new Pos(2, 2), start.plus(Dir.SE));
    }

    @Test
    void manhattanIsAbsoluteRowAndColumnDistance() {
        assertEquals(4, new Pos(0, 0).manhattan(new Pos(1, 3)));
        assertEquals(4, new Pos(1, 3).manhattan(new Pos(0, 0)));
    }

    @Test
    void cardinalTurnsCycleByQuarterTurns() {
        assertEquals(Dir.E, Dir.N.turnRight());
        assertEquals(Dir.S, Dir.E.turnRight());
        assertEquals(Dir.W, Dir.S.turnRight());
        assertEquals(Dir.N, Dir.W.turnRight());
        assertEquals(Dir.W, Dir.N.turnLeft());
        assertEquals(Dir.S, Dir.N.reverse());
        assertEquals(Dir.SE, Dir.NE.turnRight());
        assertEquals(List.of(Dir.N, Dir.E, Dir.S, Dir.W), Dir.CARDINAL);
    }
}
