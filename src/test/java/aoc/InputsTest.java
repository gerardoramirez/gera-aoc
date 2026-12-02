package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class InputsTest {
    @Test
    void personalInputIsOneFileForBothParts() {
        assertEquals(Path.of("src/main/java/y2026/day01/input.txt"), Inputs.personalPath(2026, 1));
        assertEquals(Path.of("src/main/java/y2026/day01/example2.txt"), Inputs.examplePath(2026, 1, 2));
    }

    @Test
    void partSpecificExampleWinsOverTheSharedFile(@TempDir Path root) throws IOException {
        Path dayDir = root.resolve(Inputs.dayDir(2026, 3));
        Files.createDirectories(dayDir);
        Files.writeString(dayDir.resolve("example.txt"), "shared\n");
        Files.writeString(dayDir.resolve("example1.txt"), "one\n");

        assertEquals(dayDir.resolve("example1.txt"), Inputs.resolve(root, 2026, 3, 1, true));
        assertEquals("shared", Inputs.load(root, 2026, 3, 2, true));
    }

    @Test
    void readNormalizesPaste(@TempDir Path dir) throws IOException {
        Path notes = dir.resolve("notes.txt");
        Files.writeString(notes, "\uFEFF3, 4\r\n");
        assertEquals("3, 4", Inputs.read(notes));
    }

    @Test
    void missingFileNamesThePath() {
        Path path = Path.of("src/main/java/y2026/day01/does-not-exist.txt");
        MissingInputException error = assertThrows(MissingInputException.class, () -> Inputs.read(path));
        assertTrue(error.getMessage().contains(path.toString()));
    }

    @Test
    void missingPersonalInputPointsAtThePuzzle(@TempDir Path root) {
        MissingInputException error =
                assertThrows(MissingInputException.class, () -> Inputs.load(root, 2026, 1, 1, false));
        assertTrue(error.getMessage().contains("input.txt"));
        assertTrue(error.getMessage().contains("gitignored"));
        assertTrue(error.getMessage().contains("https://adventofcode.com/2026/day/1"));
    }
}
