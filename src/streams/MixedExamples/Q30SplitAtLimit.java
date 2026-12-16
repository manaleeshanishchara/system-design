package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Split temperature readings at the first one above the limit. Everything from
 * that reading onwards goes in the second part, even if it is below the limit.
 *
 * Example: [20, 25, 40, 22], limit 30 -> before: [20, 25], after: [40, 22]
 */
public class Q30SplitAtLimit {

    static List<Integer> beforeLimitCrossed(List<Integer> readings, int limit) {
        // TODO: write logic using streams
        return readings.stream()
                .takeWhile(temp -> temp <= limit)
                .toList();
    }

    static List<Integer> fromLimitCrossed(List<Integer> readings, int limit) {
        // TODO: write logic using streams
        return readings.stream()
                .dropWhile(temp -> temp <= limit)
                .toList();
    }

    public static void main(String[] args) {
        List<Integer> readings = List.of(20, 25, 40, 22);

        Check.check(List.of(20, 25), beforeLimitCrossed(readings, 30));
        Check.check(List.of(40, 22), fromLimitCrossed(readings, 30)); // 22 is kept
        Check.check(List.of(), fromLimitCrossed(readings, 50));
    }
}
