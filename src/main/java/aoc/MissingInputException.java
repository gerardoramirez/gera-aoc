package aoc;

/** Thrown when the input file for a day is not on disk yet. */
public final class MissingInputException extends RuntimeException {
    public MissingInputException(String message) {
        super(message);
    }
}
