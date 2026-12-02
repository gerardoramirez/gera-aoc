package y2026.day01;

import aoc.Day;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * https://adventofcode.com/2026/day/1
 */
public class Day01 extends Day {
    @Override
    public Object part1(String input) {
        List<Integer> numbers = lines(input).stream().map(Integer::parseInt).collect(Collectors.toList());

        List<Integer> topThree = numbers.stream()
            // 1. Count the frequency of each number
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            // 2. Stream the map entries (Number -> Count)
            .entrySet().stream()
            // 3. Sort by count in descending order
            .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
            // 4. Take the top 3
            .limit(3)
            // 5. Extract just the numbers (keys)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

        return findProduct(topThree);
    }

    public Object part2(String input) {
        List<Integer> numbers = lines(input).stream().map(Integer::parseInt).collect(Collectors.toList());

        List<Integer> topThree = numbers.stream()
            // 1. Count the frequency of each number
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            // 2. Stream the map entries (Number -> Count)
            .entrySet().stream()
            // 3. Sort by count, least common first
            .sorted(Map.Entry.<Integer, Long>comparingByValue())
            // 4. Take the top 3
            .limit(3)
            // 5. Extract just the numbers (keys)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

        return findProduct(topThree);}

public static long findProduct(List<Integer> numbers) {
    long product = 1;
    for (int number : numbers) {
        product *= number;
    }
    return product;
}
}
