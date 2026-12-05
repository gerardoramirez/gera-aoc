package aoc.tool;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class NewDayTest {
    @Test
    void scaffoldsADayOnce(@TempDir Path root) throws IOException {
        assertEquals(0, NewDay.scaffold(root, 2026, 4));

        Path source = root.resolve("src/main/java/y2026/day04/Day04.java");
        String text = Files.readString(source);
        assertTrue(text.startsWith("package y2026.day04;\n"));
        assertTrue(text.contains("public class Day04 extends Day {\n"));
        assertTrue(text.contains("    @Override\n"));
        assertTrue(text.contains("        throw notImplemented(1);\n"));
        assertTrue(text.contains("https://adventofcode.com/2026/day/4"));
        assertTrue(text.contains("CharMap.parse(input)"));

        Path test = root.resolve("src/test/java/y2026/day04/Day04Test.java");
        String testText = Files.readString(test);
        assertTrue(testText.contains("@Disabled"));
        assertTrue(testText.contains("src/main/java/y2026/day04/example1.txt"));
        assertTrue(testText.contains("src/main/java/y2026/day04/example2.txt"));
        assertTrue(Files.isRegularFile(root.resolve("src/main/java/y2026/day04/example1.txt")));

        assertEquals(0, NewDay.scaffold(root, 2026, 4));
        assertEquals(text, Files.readString(source));
    }

    @Test
    void rejectsADayNumberOutsideTheEvent(@TempDir Path root) throws IOException {
        assertEquals(2, NewDay.scaffold(root, 2026, 0));
        assertEquals(2, NewDay.scaffold(root, 2026, 26));
        assertEquals(2, NewDay.scaffold(root, 2014, 1));
        assertFalse(Files.exists(root.resolve("src")));
    }
}
