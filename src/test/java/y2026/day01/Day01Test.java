package y2026.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.Inputs;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day01Test {
    private final Day01 day = new Day01();

    @Disabled("Paste the example into src/main/java/y2026/day01/example1.txt and set the expected answer.")
    @Test
    void part1_example() {
        assertEquals(57, 43, 76, day.part1(Inputs.read("src/main/java/y2026/day01/example1.txt")));
    }

    @Disabled("Part 2's example is src/main/java/y2026/day01/example2.txt when it differs from part 1.")
    @Test
    void part2_example() {
        assertEquals(0L, day.part2(Inputs.read("src/main/java/y2026/day01/example2.txt")));
    }
}
