package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Return the numbers found in both lists, without repeats, in the order of the
 * first list.
 *
 * Example: [1, 2, 2, 3] and [2, 3, 4] -> [2, 3]
 */
public class Q36CommonNumbers {

    static List<Integer> common(List<Integer> first, List<Integer> second) {
        // TODO: write logic using streams
        return first.stream()
                .distinct()
                .filter(second::contains)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Check.check(List.of(2, 3), common(List.of(1, 2, 2, 3), List.of(2, 3, 4)));
        Check.check(List.of(), common(List.of(1, 2), List.of(3, 4)));
    }
}
