package aoc.tool;

import aoc.Days;
import aoc.Inputs;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/** Creates the class, test, and example file for one day. */
public final class NewDay {
    private NewDay() {}

    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.out.println("Usage: ./gradlew newDay -Pday=<1-" + Days.LAST + ">");
            System.out.println("       ./gradlew newDay -Pyear=2015 -Pday=1");
            System.exit(2);
            return;
        }
        int year;
        int day;
        try {
            year = Integer.parseInt(args[0]);
            day = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Year and day must be numbers, got: " + args[0] + " " + args[1]);
            System.exit(2);
            return;
        }
        int status = scaffold(Path.of(".").toAbsolutePath().normalize(), year, day);
        if (status != 0) {
            System.exit(status);
        }
    }

    public static int scaffold(Path root, int year, int day) throws IOException {
        if (year < Days.FIRST_YEAR || year > Days.LAST_YEAR) {
            System.out.println("Year must be " + Days.FIRST_YEAR + ".." + Days.LAST_YEAR + ", got " + year);
            return 2;
        }
        if (day < 1 || day > Days.LAST) {
            System.out.println("Day must be 1.." + Days.LAST + ", got " + day);
            return 2;
        }

        String packageName = Days.packageName(year, day);
        String className = "Day%02d".formatted(day);
        Path source = root.resolve("src/main/java/" + packageName.replace('.', '/') + "/" + className + ".java");
        Path test = root.resolve("src/test/java/" + packageName.replace('.', '/') + "/" + className + "Test.java");
        Path example = root.resolve(Inputs.examplePath(year, day, 1));

        var created = new ArrayList<Path>();
        if (writeIfAbsent(source, daySource(year, day))) {
            created.add(source);
        }
        if (writeIfAbsent(test, testSource(year, day))) {
            created.add(test);
        }
        if (writeIfAbsent(example, "\n")) {
            created.add(example);
        }

        if (created.isEmpty()) {
            System.out.println("Day " + day + " of " + year + " already exists.");
            return 0;
        }
        System.out.println("Created " + year + " day " + day);
        for (Path path : created) {
            System.out.println("  " + display(root, path));
        }
        return 0;
    }

    private static boolean writeIfAbsent(Path path, String content) throws IOException {
        if (Files.exists(path)) {
            return false;
        }
        Files.createDirectories(path.getParent());
        Files.writeString(path, content);
        return true;
    }

    private static String display(Path root, Path path) {
        return root.relativize(path).toString().replace('\\', '/');
    }

    private static String daySource(int year, int day) {
        return """
                package y%1$d.day%2$02d;

                import aoc.Day;

                /**
                 * https://adventofcode.com/%1$d/day/%2$d
                 */
                public class Day%2$02d extends Day {
                    @Override
                    public Object part1(String input) {
                        // lines(input)      non-blank lines, trimmed
                        // rawLines(input)   every line, blank lines kept
                        // blocks(input)     chunks split by a blank line
                        // tokens(input)     comma or whitespace separated
                        // numbers(input)    every integer in the text
                        // grid(input)       char[row][col]
                        // CharMap.parse(input)  walkable map in aoc.util
                        throw notImplemented(1);
                    }
                }
                """.formatted(year, day);
    }

    private static String testSource(int year, int day) {
        return """
                package y%1$d.day%2$02d;

                import static org.junit.jupiter.api.Assertions.assertEquals;

                import aoc.Inputs;
                import org.junit.jupiter.api.Disabled;
                import org.junit.jupiter.api.Test;

                class Day%2$02dTest {
                    private final Day%2$02d day = new Day%2$02d();

                    @Disabled("Paste the example into src/main/java/y%1$d/day%2$02d/example1.txt and set the expected answer.")
                    @Test
                    void part1_example() {
                        assertEquals(0L, day.part1(Inputs.read("src/main/java/y%1$d/day%2$02d/example1.txt")));
                    }

                    @Disabled("Part 2's example is src/main/java/y%1$d/day%2$02d/example2.txt when it differs from part 1.")
                    @Test
                    void part2_example() {
                        assertEquals(0L, day.part2(Inputs.read("src/main/java/y%1$d/day%2$02d/example2.txt")));
                    }
                }
                """.formatted(year, day);
    }
}
