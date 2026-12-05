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

    @Override
    public Object part2(String input) {
        String program = input.trim();
        int[] left = new int[COLORS.length()];
        for (int i = 0; i < program.length(); i++) {
            int color = COLORS.indexOf(program.charAt(i));
            left[color] = left[color] + 1;
        }

        int slot = 0;
        long distance = 0;
        int remaining = program.length();
        while (remaining > 0) {
            for (int behind = 0; behind < COLORS.length(); behind++) {
                int color = slot - behind;
                if (color < 0) {
                    color = color + COLORS.length();
                }
                if (left[color] > 0) {
                    int step = COLORS.length() - behind;
                    left[color] = left[color] - 1;
                    distance = distance + step;
                    slot = color;
                    remaining = remaining - 1;
                    break;
                }
            }
        }
        return distance;
    }
}
