package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Cut a list into smaller lists of the given size. The last one may be
 * shorter. The size must be at least 1.
 *
 * Example: [1, 2, 3, 4, 5], size 2 -> [[1, 2], [3, 4], [5]]
 */
public class Q39SplitIntoChunks {

    static List<List<Integer>> chunks(List<Integer> numbers, int size) {
        // TODO: write logic using streams
        return IntStream.range(0, (numbers.size() + size - 1) / size)
                .mapToObj(i -> numbers.subList(i * size, Math.min((i + 1) * size, numbers.size())))
                .toList();
    }

    public static void main(String[] args) {
        Check.check(List.of(List.of(1, 2), List.of(3, 4), List.of(5)), chunks(List.of(1, 2, 3, 4, 5), 2));
        Check.check(List.of(List.of(1, 2)), chunks(List.of(1, 2), 10));
        Check.check(List.of(), chunks(List.of(), 3));
    }
}
