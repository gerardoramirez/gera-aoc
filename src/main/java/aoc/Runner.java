package aoc;

import java.util.List;
import java.util.Locale;

/** Command line entry point. Prefer {@code ./solve} over calling this class directly. */
public final class Runner {
    private Runner() {}

    public static void main(String[] args) {
        try {
            int status = run(args);
            if (status != 0) {
                System.exit(status);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println();
            usage();
            System.exit(2);
        }
    }

    static int run(String[] args) {
        if (args.length == 0 || args[0].equals("help") || args[0].equals("--help")) {
            usage();
            return 0;
        }

        Parsed parsed = parse(args);
        Day day = Days.get(parsed.year, parsed.day);
        System.out.println(day.name());
        System.out.println(Days.url(parsed.year, parsed.day));
        System.out.println(parsed.example ? "Input: example" : "Input: your puzzle input");

        int ran = 0;
        int failed = 0;
        List<Integer> parts = parsed.onlyPart == null ? List.of(1, 2) : List.of(parsed.onlyPart);
        for (int part : parts) {
            String input;
            try {
                input = Inputs.load(parsed.year, parsed.day, part, parsed.example);
            } catch (MissingInputException e) {
                boolean neededNow = parsed.onlyPart != null || part == 1;
                if (neededNow) {
                    System.out.println(e.getMessage().stripTrailing());
                    failed++;
                } else {
                    System.out.printf(
                            "  part %d: skipped, missing %s%n",
                            part, Inputs.resolve(parsed.year, parsed.day, part, parsed.example));
                }
                continue;
            }

            long started = System.nanoTime();
            try {
                Object answer = invoke(day, part, input);
                double millis = (System.nanoTime() - started) / 1_000_000.0;
                if (answer == null) {
                    System.out.printf("  part %d: null%n", part);
                    failed++;
                    continue;
                }
                System.out.printf(Locale.ROOT, "  part %d: %s  (%.2f ms)%n", part, answer, millis);
                ran++;
            } catch (NotImplementedException e) {
                System.out.printf("  part %d: not implemented%n", part);
                if (parsed.onlyPart != null) {
                    failed++;
                }
            } catch (Exception e) {
                System.out.printf("  part %d failed:%n", part);
                e.printStackTrace(System.out);
                failed++;
            }
        }
        return failed > 0 || ran == 0 ? 1 : 0;
    }

    private static Object invoke(Day day, int part, String input) {
        return switch (part) {
            case 1 -> day.part1(input);
            case 2 -> day.part2(input);
            default -> throw new IllegalArgumentException("Part must be 1 or 2");
        };
    }

    private static Parsed parse(String[] args) {
        int first = parseNumber(args[0], "Year or day");
        int year;
        int day;
        int index;
        if (first > Days.LAST) {
            if (first < Days.FIRST_YEAR || first > Days.LAST_YEAR) {
                throw new IllegalArgumentException("Expected a day 1.." + Days.LAST + " or a year "
                        + Days.FIRST_YEAR + ".." + Days.LAST_YEAR + ", got " + first);
            }
            if (args.length < 2) {
                throw new IllegalArgumentException(
                        "Day is required after the year. Example: ./solve " + first + " 1");
            }
            year = first;
            day = parseDay(args[1]);
            index = 2;
        } else {
            year = Days.DEFAULT_YEAR;
            day = parseDay(args[0]);
            index = 1;
        }

        Integer onlyPart = null;
        boolean example = false;
        for (int i = index; i < args.length; i++) {
            String arg = args[i];
            if (arg.equals("example")) {
                example = true;
                continue;
            }
            if (onlyPart != null || !arg.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("Unknown argument: " + arg);
            }
            int part = Integer.parseInt(arg);
            if (part < 1 || part > 2) {
                throw new IllegalArgumentException("Part must be 1 or 2");
            }
            onlyPart = part;
        }
        return new Parsed(year, day, onlyPart, example);
    }

    private static int parseDay(String text) {
        int day = parseNumber(text, "Day");
        if (day < 1 || day > Days.LAST) {
            throw new IllegalArgumentException("Day must be 1.." + Days.LAST + ", got " + day);
        }
        return day;
    }

    private static int parseNumber(String text, String label) {
        if (text.isEmpty() || !text.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException(label + " must be a number, got: " + text);
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a number, got: " + text);
        }
    }

    private static void usage() {
        System.out.println("""
                Run an Advent of Code day.

                  ./solve <day>
                  ./solve <day> <part>
                  ./solve <day> example
                  ./solve <day> <part> example
                  ./solve <year> <day>

                <day> is 1..25. <part> is 1 or 2. Without a part, both parts run.
                The year defaults to 2026. Each year is a folder under src/main/java, and each
                day is a folder inside that year. "example" reads exampleN.txt in the day
                folder, or example.txt when that part file is absent. Otherwise the runner
                reads input.txt in the day folder, which is gitignored.

                Start a new day with:
                  ./gradlew newDay -Pday=2
                """);
    }

    private record Parsed(int year, int day, Integer onlyPart, boolean example) {}
}
