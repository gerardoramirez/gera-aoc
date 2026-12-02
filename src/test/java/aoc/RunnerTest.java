package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class RunnerTest {
    @Test
    void day1KnowsItsYearAndNumber() {
        Day day = Days.get(Days.DEFAULT_YEAR, 1);
        assertEquals(2026, day.year());
        assertEquals(1, day.number());
        assertEquals("Day 1", day.name());
        assertEquals("https://adventofcode.com/2026/day/1", Days.url(2026, 1));
    }

    @Test
    void missingClassTellsYouHowToScaffold() {
        assertEquals("./gradlew newDay -Pday=4", Days.scaffoldCommand(2026, 4));
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> Days.get(2015, 25));
        assertTrue(error.getMessage().contains("./gradlew newDay -Pyear=2015 -Pday=25"));
    }

    @Test
    void exampleRunNamesTheDay() {
        String output = capture(() -> Runner.run(new String[] {"1", "example"}));
        assertTrue(output.contains("https://adventofcode.com/2026/day/1"));
        assertTrue(output.contains("Input: example"));
    }

    @Test
    void explicitYearReachesThatDay() {
        String output = capture(() -> Runner.run(new String[] {"2026", "1", "example"}));
        assertTrue(output.contains("https://adventofcode.com/2026/day/1"));
        assertTrue(output.contains("Input: example"));
    }

    @Test
    void acceptsAPartAndExampleInEitherOrder() {
        capture(() -> Runner.run(new String[] {"1", "example", "1"}));
        capture(() -> Runner.run(new String[] {"1", "2", "example"}));
    }

    @Test
    void rejectsUnknownArguments() {
        assertThrows(IllegalArgumentException.class, () -> Runner.run(new String[] {"1", "nope"}));
        assertThrows(IllegalArgumentException.class, () -> Runner.run(new String[] {"1", "3"}));
        assertThrows(IllegalArgumentException.class, () -> Runner.run(new String[] {"1999", "1"}));
        assertThrows(IllegalArgumentException.class, () -> Runner.run(new String[] {"2025"}));
    }

    @Test
    void usagePrintsWhenAsked() {
        String output = capture(() -> assertEquals(0, Runner.run(new String[0])));
        assertTrue(output.contains("./solve <day>"));
        assertTrue(output.contains("newDay"));
    }

    private static String capture(Runnable action) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            action.run();
            return buffer.toString(StandardCharsets.UTF_8);
        } finally {
            System.setOut(original);
        }
    }
}
