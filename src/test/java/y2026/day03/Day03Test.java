package y2026.day03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.Inputs;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day03Test {
    private final Day03 day = new Day03();

    @Test
    void part1_examples() {
        assertEquals(1L, day.part1("""
                #...#
                .....
                .....
                .....
                #...#
                """));
        assertEquals(1L, day.part1("""
                .#..#
                .....
                .....
                .#..#
                """));
        assertEquals(1L, day.part1("""
                .....
                .....
                .....
                .##..
                .##..
                """));
        assertEquals(1L, day.part1("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """));
        assertEquals(2L, day.part1("""
                #..#
                .##.
                .##.
                #..#
                """));
        assertEquals(2L, day.part1("""
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """));
        assertEquals(2L, day.part1("""
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
                """));
        assertEquals(2L, day.part1("""
                .##..
                .##.#
                .....
                #.##.
                ..##.
                """));
        assertEquals(5L, day.part1("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """));
        assertEquals(30L, day.part1("""
                #####
                #####
                #####
                #####
                #####
                """));
    }

    @Test
    void part1_example() {
        assertEquals(2L, day.part1(Inputs.read("src/main/java/y2026/day03/example1.txt")));
    }

    @Disabled("Part 2's example is src/main/java/y2026/day03/example2.txt when it differs from part 1.")
    @Test
    void part2_example() {
        assertEquals(0L, day.part2(Inputs.read("src/main/java/y2026/day03/example2.txt")));
    }
}
