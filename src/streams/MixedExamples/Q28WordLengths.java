package streams.MixedExamples;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Build a map from each word to its length. The list may repeat a word.
 *
 * Example: [java, is, java] -> {is=2, java=4}
 */
public class Q28WordLengths {

    static Map<String, Integer> wordLengths(List<String> words) {
        // TODO: write logic using streams
        return words.stream()
                .collect(Collectors.toMap(
                    word -> word, 
                    word -> word.length(),
                    (existing, replacement) -> existing
                ));
    }

    public static void main(String[] args) {
        Check.check(Map.of("java", 4, "is", 2), wordLengths(List.of("java", "is", "java")));
        Check.check(Map.of(), wordLengths(List.of()));
    }
}
