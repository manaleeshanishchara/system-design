package streams.common;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

// Compares your answer with the expected one. You don't need to change this file.
public class Check {

    public static void check(Object expected, Object actual) {
        System.out.println(Objects.equals(expected, actual) ? "PASS" : "NOT YET");
        System.out.println("  expected: " + show(expected));
        System.out.println("  actual:   " + show(actual));
    }

    // Maps have no fixed order, so sort the keys to make them easy to compare
    private static Object show(Object value) {
        return value instanceof Map<?, ?> map ? new TreeMap<>(map) : value;
    } 
}
