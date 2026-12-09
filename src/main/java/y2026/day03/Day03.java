package y2026.day03;

import aoc.Day;
import aoc.util.CharMap;
import aoc.util.Pos;
import java.util.List;

/**
 * https://adventofcode.com/2026/day/3
 */
public class Day03 extends Day {
    @Override
    public Object part1(String input) {
        CharMap map = CharMap.parse(input);
        List<Pos> marks = map.find('#');
        long squares = 0;
        for (Pos topLeft : marks) {
            for (Pos topRight : marks) {
                if (topRight.row() != topLeft.row() || topRight.col() <= topLeft.col()) {
                    continue;
                }
                int side = topRight.col() - topLeft.col();
                Pos bottomLeft = new Pos(topLeft.row() + side, topLeft.col());
                Pos bottomRight = new Pos(topRight.row() + side, topRight.col());
                if (map.contains(bottomLeft)
                        && map.get(bottomLeft) == '#'
                        && map.contains(bottomRight)
                        && map.get(bottomRight) == '#') {
                    squares = squares + 1;
                }
            }
        }
        return squares;
    }
}
