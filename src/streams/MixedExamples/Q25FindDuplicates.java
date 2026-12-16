package streams.MixedExamples;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Return the numbers that appear more than once, each listed one time, in the
 * order they first appear.
 *
 * Example: [4, 1, 4, 2, 1] -> [4, 1]
 */
public class Q25FindDuplicates {

    static List<Integer> duplicates(List<Integer> numbers) {
        // TODO: write logic using streams
        return numbers.stream()
                .collect(Collectors.groupingBy(n -> n, LinkedHashMap::new ,Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Check.check(List.of(4, 1), duplicates(List.of(4, 1, 4, 2, 1)));
        Check.check(List.of(7), duplicates(List.of(7, 7, 7)));
        Check.check(List.of(), duplicates(List.of(1, 2, 3)));
    }
}
