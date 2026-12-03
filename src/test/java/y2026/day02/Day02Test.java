package y2026.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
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

    @Disabled("Part 2 is not available yet.")
    @Test
    void part2_example() {
        assertEquals(0L, day.part2(""));
    }
}
