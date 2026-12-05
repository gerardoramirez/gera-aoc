# Advent of Code

Java project for [Advent of Code](https://adventofcode.com) puzzles. Each day has two parts and one puzzle input. The published example checks in with the code. Your puzzle input stays out of git.

Requires Java 21 or newer. The code targets Java 21. The first `./solve` or `./gradlew` command downloads Gradle.

## Solve a day

Day 1 of 2026 is already scaffolded.

1. Log in and copy your puzzle input into `src/main/java/y2026/day01/input.txt`. Create the file. It is gitignored.
2. Run it:

```bash
./solve 1
```

3. Submit the printed answer on the site. Then implement `part2`. Both parts read the same input file.

Check a solution against the published example before using your input:

```bash
./solve 1 example
./solve 1 2 example
./gradlew test
```

`./solve 1` runs both parts. A missing part 2 is skipped. Naming a part that is missing or not written fails the command, so a wrong file does not look like a wrong answer.

Another year is the same command with the year first:

```bash
./solve 2025 1
./gradlew newDay -Pyear=2025 -Pday=1
```

## Start another day

```bash
./gradlew newDay -Pday=2
```

That creates the day inside the year folder:

- `src/main/java/y2026/day02/Day02.java`
- `src/test/java/y2026/day02/Day02Test.java`
- `src/main/java/y2026/day02/example1.txt`

Paste the example from the site into `example1.txt`, put the expected answer in the test, and remove `@Disabled`. Your puzzle input goes in `src/main/java/y2026/day02/input.txt`, next to the class. If part 2 has a different example, put it in `example2.txt`. A shared `example.txt` is used only when the part-specific example file is absent.

A new year is the same shape. `./gradlew newDay -Pyear=2025 -Pday=1` creates `src/main/java/y2025/day01/`. The year has to be written `y2025` because a Java package cannot start with a digit.

## Where the code goes

`Day` holds the parsing helpers: `lines`, `rawLines`, `blocks`, `tokens`, `numbers`, and `grid`. `aoc.util` holds the types you walk with: `Pos`, `Dir`, and `CharMap`. `CharMap.parse(input)` is the grid with bounds, `find`, and neighbors. `Day.grid` is still the raw `char[][]` when you want the array. A solution returns a `long`, a `BigInteger`, or a `String`. Tests compare with `equals`, so `assertEquals(11L, day.part1(input))` matches a returned `long`.

Running `./solve` with no arguments prints the full usage. `./gradlew run --args="1 example"` is the same command without the wrapper script.
