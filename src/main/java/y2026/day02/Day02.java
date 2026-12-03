package y2026.day02;

import aoc.Day;

public class Day02 extends Day {
    private static final String COLORS = "roygbv";

    @Override
    public Object part1(String input) {
        String program = input.trim();
        int slot = 0;
        long distance = 0;
        for (int i = 0; i < program.length(); i++) {
            int target = COLORS.indexOf(program.charAt(i));
            int step = target - slot;
            if (step <= 0) {
                step += COLORS.length();
            }
            distance += step;
            slot = target;
        }
        return distance;
    }
}
