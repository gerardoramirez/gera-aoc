package y2026.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day02Test {
    private final Day02 day = new Day02();

    @Test
    void part1_examples() {
        assertEquals(16L, day.part1("obbvb"));
        assertEquals(11L, day.part1("roygbv"));
        assertEquals(30L, day.part1("vbgyor"));
        assertEquals(35L, day.part1("vvvvvv"));
    }

    @Test
    void part2_examples() {
        assertEquals(32L, day.part2("rybryb"));
        assertEquals(33L, day.part2("vrvbvg"));
        assertEquals(55L, day.part2("groovyyoyo"));
        assertEquals(103L, day.part2("roygbvroygbvroygbv"));
    }
}
