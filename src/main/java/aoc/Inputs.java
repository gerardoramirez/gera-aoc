package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Reads puzzle input from {@code src/main/java/yYYYY/dayNN/}, next to that day's class. */
public final class Inputs {
    private Inputs() {}

    public static Path dayDir(int year, int day) {
        return Path.of("src", "main", "java", "y" + year, "day%02d".formatted(day));
    }

    public static Path examplePath(int year, int day, int part) {
        return dayDir(year, day).resolve("example%d.txt".formatted(part));
    }

    public static Path personalPath(int year, int day) {
        return dayDir(year, day).resolve("input.txt");
    }

    /**
     * Example files are {@code example1.txt} and {@code example2.txt}. If the part-specific file
     * is missing and {@code example.txt} exists, that shared file is used. Both parts read the
     * personal puzzle input from {@code input.txt}.
     */
    public static Path resolve(int year, int day, int part, boolean example) {
        return resolve(Path.of(""), year, day, part, example);
    }

    static Path resolve(Path root, int year, int day, int part, boolean example) {
        Path directory = root.resolve(dayDir(year, day));
        if (!example) {
            return directory.resolve("input.txt");
        }
        Path specific = directory.resolve("example%d.txt".formatted(part));
        if (Files.isRegularFile(specific)) {
            return specific;
        }
        Path shared = directory.resolve("example.txt");
        if (Files.isRegularFile(shared)) {
            return shared;
        }
        return specific;
    }

    public static String load(int year, int day, int part, boolean example) {
        return load(Path.of(""), year, day, part, example);
    }

    static String load(Path root, int year, int day, int part, boolean example) {
        Path path = resolve(root, year, day, part, example);
        if (!Files.isRegularFile(path)) {
            throw missing(path, year, day, part, example);
        }
        return read(path);
    }

    public static String read(String relativePath) {
        return read(Path.of(relativePath));
    }

    public static String read(Path path) {
        if (!Files.isRegularFile(path)) {
            throw new MissingInputException("""
                    Missing %s
                    Paste the puzzle input into this file.
                    """.formatted(path));
        }
        try {
            String text = Files.readString(path);
            if (text.startsWith("\uFEFF")) {
                text = text.substring(1);
            }
            return text.replace("\r\n", "\n").replace('\r', '\n').stripTrailing();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static MissingInputException missing(Path path, int year, int day, int part, boolean example) {
        if (example) {
            return new MissingInputException("""
                    Missing %s
                    Paste the Part %d example from %s into that file.
                    """.formatted(path, part, Days.url(year, day)));
        }
        return new MissingInputException("""
                Missing %s
                Log in, open %s, and paste your puzzle input into that file.
                This file is gitignored. Both parts use it.
                """.formatted(path, Days.url(year, day)));
    }
}
