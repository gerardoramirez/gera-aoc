package aoc;

/** Finds the class for a day number. Classes live in {@code yYYYY/dayNN/DayNN}. */
public final class Days {
    public static final int LAST = 25;
    public static final int DEFAULT_YEAR = 2026;
    public static final int FIRST_YEAR = 2015;
    public static final int LAST_YEAR = 2099;

    private Days() {}

    public static String url(int year, int day) {
        return "https://adventofcode.com/" + year + "/day/" + day;
    }

    public static String packageName(int year, int day) {
        return "y%d.day%02d".formatted(year, day);
    }

    static String scaffoldCommand(int year, int day) {
        if (year == DEFAULT_YEAR) {
            return "./gradlew newDay -Pday=" + day;
        }
        return "./gradlew newDay -Pyear=" + year + " -Pday=" + day;
    }

    public static Day get(int year, int day) {
        if (year < FIRST_YEAR || year > LAST_YEAR) {
            throw new IllegalArgumentException("Year must be " + FIRST_YEAR + ".." + LAST_YEAR + ", got " + year);
        }
        if (day < 1 || day > LAST) {
            throw new IllegalArgumentException("Day must be 1.." + LAST + ", got " + day);
        }
        String className = packageName(year, day) + ".Day%02d".formatted(day);
        try {
            Class<?> type = Class.forName(className);
            if (!Day.class.isAssignableFrom(type)) {
                throw new IllegalStateException(className + " is not a Day");
            }
            return (Day) type.getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException(
                    "No class " + className + ". Create it with: " + scaffoldCommand(year, day), e);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not create " + className, e);
        }
    }
}
