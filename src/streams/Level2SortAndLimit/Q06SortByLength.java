package streams.Level2SortAndLimit;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Sort the words from shortest to longest. Words of the same length go in
 * alphabetical order.
 *
 * Example: [pear, fig, kiwi] -> [fig, kiwi, pear]
 */
public class Q06SortByLength {

    static List<String> sortByLength(List<String> words) {
        // TODO: write logic using streams
        List<String> sortByLength = words.stream()
                                         .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                                         .toList();

        // Map<Integer, List<String>> sortedMap = words.stream()
        //                                             .collect(Collectors.groupingBy(String::length, HashMap::new,Collectors.toList()));
        // System.out.println(sortedMap);
        return sortByLength;
    }

    public static void main(String[] args) {
        Check.check(List.of("fig", "kiwi", "pear", "banana"), sortByLength(List.of("pear", "banana", "fig", "kiwi")));
        Check.check(List.of("a", "b", "cc"), sortByLength(List.of("cc", "b", "a")));
    }
}
