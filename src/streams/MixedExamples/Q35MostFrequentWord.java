package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Return the word used most often. If two words tie, return the one that comes
 * first. Return an empty Optional for an empty list.
 *
 * Example: [tea, milk, tea] -> Optional[tea]
 */
public class Q35MostFrequentWord {

    static Optional<String> mostFrequent(List<String> words) {
        // TODO: write logic using streams
        return words.stream()
                .collect(Collectors.groupingBy(n->n, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public static void main(String[] args) {
        Check.check(Optional.of("tea"), mostFrequent(List.of("milk", "tea", "tea")));
        Check.check(Optional.of("milk"), mostFrequent(List.of("milk", "tea", "tea", "milk")));
        Check.check(Optional.empty(), mostFrequent(List.of()));
    }
}
